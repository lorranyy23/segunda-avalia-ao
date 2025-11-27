public class ConversorTemperatura {

    public static void main(String[] args) {
        // Inicializa o Scanner para ler a entrada do usuário
        Scanner scanner = new Scanner(System.in);

        // Define a precisão do formato de saída para uma casa decimal (padrão do exemplo)
        // Usaremos %.2f para maior precisão em Kelvin.
        String formatoDecimal = "%.2f"; 

        // --- 1. Entrada de Dados: Receber a temperatura em Celsius ---
        System.out.println("--- Conversor de Temperatura (°C para °F e K) ---");
        System.out.print("Por favor, digite a temperatura em graus Celsius (°C): ");

        double celsius;
        
        // Garante que a entrada seja um número
        while (!scanner.hasNextDouble()) {
            System.out.println("Entrada inválida. Por favor, digite um valor numérico para a temperatura.");
            scanner.next(); // Descarta a entrada incorreta
            System.out.print("Digite a temperatura em graus Celsius (°C): ");
        }
        
        celsius = scanner.nextDouble();

        // --- 2. Cálculos das Conversões ---

        // Fórmula 1: Fahrenheit (°F) = (Celsius (°C) × 9/5) + 32
        // Em Java, 9/5 deve ser escrito como 9.0/5.0 para garantir a divisão de ponto flutuante.
        double fahrenheit = (celsius * 9.0/5.0) + 32.0; 

        // Fórmula 2: Kelvin (K) = Celsius (°C) + 273.15
        double kelvin = celsius + 273.15; 
        
        // --- 3. Apresentação dos Resultados ---
        System.out.println("\n==========================================");
        System.out.println("          RESULTADOS DA CONVERSÃO");
        System.out.println("==========================================");

        // Temperatura em Celsius original
        System.out.printf("Temperatura em Celsius: " + formatoDecimal + " °C\n", celsius);

        // Temperatura convertida para Fahrenheit
        System.out.printf("Temperatura em Fahrenheit: " + formatoDecimal + " °F\n", fahrenheit);

        // Temperatura convertida para Kelvin
        System.out.printf("Temperatura em Kelvin: " + formatoDecimal + " K\n", kelvin);

        System.out.println("==========================================");

        // Fecha o scanner
        scanner.close();
    }
}