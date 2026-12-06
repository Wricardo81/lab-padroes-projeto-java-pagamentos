import com.desafio.pagamentos.PagamentoService;
import com.desafio.pagamentos.factory.PagamentoFactory;
import com.desafio.pagamentos.strategy.PagamentoStrategy;
import com.desafio.pagamentos.strategy.PixStrategy;
import com.desafio.pagamentos.strategy.BoletoStrategy;
import com.desafio.pagamentos.strategy.CartaoCreditoStrategy;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class PaymentTests {

    private static int passed = 0;
    private static int failed = 0;

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Assertion failed");
        }
    }

    private static void test(String name, Runnable action) {
        try {
            action.run();
            passed++;
            System.out.println("PASS: " + name);
        } catch (Throwable error) {
            failed++;
            System.out.println("FAIL: " + name
                + " | " + error.getClass().getSimpleName());
        }
    }

    private static void verifyOutput(PagamentoStrategy strategy) {
        PrintStream original = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();

        try {
            System.setOut(new PrintStream(
                buffer, true, StandardCharsets.UTF_8
            ));

            strategy.processarPagamento(100.0);
        } finally {
            System.setOut(original);
        }

        check(buffer.size() > 0);
    }

    public static void main(String[] args) {

        test("Pix strategy", () ->
            verifyOutput(new PixStrategy("test@example.invalid"))
        );

        test("Boleto strategy", () ->
            verifyOutput(new BoletoStrategy("00000000000"))
        );

        test("Credit card strategy", () ->
            verifyOutput(new CartaoCreditoStrategy("0000000000000000", "Test User", "12/30", "000"))
        );

        test("Factory rejects unsupported type", () -> {
            boolean rejected = false;

            try {
                PagamentoFactory.criarPagamentoStrategy(
                    "__unsupported__"
                );
            } catch (IllegalArgumentException expected) {
                rejected = true;
            }

            check(rejected);
        });

        test("Service delegates payment amount", () -> {
            double[] captured = { -1.0 };
            int[] calls = { 0 };

            PagamentoService service = new PagamentoService();

            service.setPagamentoStrategy(value -> {
                captured[0] = value;
                calls[0]++;
            });

            service.realizarPagamento(125.50);

            check(captured[0] == 125.50);
            check(calls[0] == 1);
        });

        test("Service rejects missing strategy", () -> {
            PagamentoService service = new PagamentoService();

            boolean rejected = false;

            try {
                service.realizarPagamento(100.0);
            } catch (IllegalStateException expected) {
                rejected = true;
            }

            check(rejected);
        });

        test("Service supports changing strategy", () -> {
            int[] first = { 0 };
            int[] second = { 0 };

            PagamentoService service = new PagamentoService();

            service.setPagamentoStrategy(value -> first[0]++);
            service.realizarPagamento(10.0);

            service.setPagamentoStrategy(value -> second[0]++);
            service.realizarPagamento(20.0);

            check(first[0] == 1);
            check(second[0] == 1);
        });

        test("Factory creates Pix", () ->
            check(PagamentoFactory.criarPagamentoStrategy("PIX")
                instanceof PixStrategy)
        );

        test("Factory creates Boleto", () ->
            check(PagamentoFactory.criarPagamentoStrategy("BOLETO")
                instanceof BoletoStrategy)
        );

        test("Factory creates Credit Card", () ->
            check(PagamentoFactory.criarPagamentoStrategy("CREDITO")
                instanceof CartaoCreditoStrategy)
        );

        test("Factory accepts lowercase", () ->
            check(PagamentoFactory.criarPagamentoStrategy("pix")
                instanceof PixStrategy)
        );

        test("Credit card number is masked", () -> {
            PrintStream original = System.out;
            ByteArrayOutputStream buffer = new ByteArrayOutputStream();

            try {
                System.setOut(new PrintStream(
                    buffer, true, StandardCharsets.UTF_8
                ));

                new CartaoCreditoStrategy(
                    "0000111122223333",
                    "Test User", "12/30", "000"
                ).processarPagamento(100.0);
            } finally {
                System.setOut(original);
            }

            String output = buffer.toString(StandardCharsets.UTF_8);

            check(output.contains("**** 3333"));
            check(!output.contains("0000111122223333"));
            check(!output.contains("0000 1111 2222 3333"));
        });

        System.out.println("JAVA PASSED: " + passed);
        System.out.println("JAVA FAILED: " + failed);

        if (failed != 0 || passed != 12) {
            System.exit(1);
        }
    }
}
