package projetopizzaria;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.DateTimeException;
public class validarcartao {
	private static final DateTimeFormatter INPUT_FORMATTER = DateTimeFormatter.ofPattern("MM/yy");

    /**
     * Verifica se o número do cartão é válido usando o algoritmo de Luhn.
     *
     * @param cardNumber O número do cartão de crédito como uma string.
     * @return true se o número do cartão for válido, false caso contrário.
     */
    public static boolean isValidCardNumber(String cardNumber) {
        // Remove espaços e caracteres não numéricos
        String sanitizedNumber = cardNumber.replaceAll("\\D", "");

        // Verifica se a string resultante é vazia
        if (sanitizedNumber.isEmpty()) {
            return false;
        }

        // Converte a string em um array de dígitos
        int length = sanitizedNumber.length();
        int[] digits = new int[length];
        for (int i = 0; i < length; i++) {
            digits[i] = Character.getNumericValue(sanitizedNumber.charAt(i));
        }

        // Aplica o algoritmo de Luhn
        int sum = 0;
        boolean alternate = false;
        for (int i = length - 1; i >= 0; i--) {
            int digit = digits[i];
            if (alternate) {
                digit *= 2;
                if (digit > 9) {
                    digit -= 9;
                }
            }
            sum += digit;
            alternate = !alternate;
        }

        // O número do cartão é válido se a soma for múltiplo de 10
        return (sum % 10 == 0);
    }
    public static boolean isDataVencimentoValida(String dataVencimentoStr) {
        // Define o formato da data do cartão
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/yyyy");

        try {
            // Converte a string para LocalDate usando o primeiro dia do mês
            LocalDate dataVencimento = LocalDate.parse("01/" + dataVencimentoStr, formatter);
            LocalDate hoje = LocalDate.now();

            // Cria uma data de vencimento com o último dia do mês
            LocalDate ultimoDiaVencimento = dataVencimento.withDayOfMonth(dataVencimento.lengthOfMonth());

            // Verifica se a data de vencimento é maior ou igual à data atual
            return !ultimoDiaVencimento.isBefore(hoje);
        } catch (DateTimeParseException e) {
            // Se a data estiver em um formato inválido, retorna false
            System.out.println("Formato de data inválido.");
            return false;
        }
    }
}
