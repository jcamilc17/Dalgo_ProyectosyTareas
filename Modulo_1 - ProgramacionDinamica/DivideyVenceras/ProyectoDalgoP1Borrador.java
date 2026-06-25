public class ProyectoDalgoP1Borrador {

    public static String[][] transformSentence(String sentence, int lineWidth) {
        String[] words = sentence.split(" ");
        java.util.List<String> lines = new java.util.ArrayList<>();
        StringBuilder currentLine = new StringBuilder();
        for (String word : words) {
            if (currentLine.length() + word.length() + (currentLine.length() > 0 ? 1 : 0) > lineWidth) {
                if (currentLine.length() > 0) {
                    lines.add(currentLine.toString());
                    currentLine = new StringBuilder();
                }
                // If word is longer than lineWidth, place it anyway (though it might overflow, but assume not)
                currentLine.append(word);
            } else {
                if (currentLine.length() > 0) {
                    currentLine.append(" ");
                }
                currentLine.append(word);
            }
        }
        if (currentLine.length() > 0) {
            lines.add(currentLine.toString());
        }
        // Now convert to String[][]
        String[][] result = new String[lines.size()][lineWidth];
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            for (int j = 0; j < lineWidth; j++) {
                if (j < line.length()) {
                    result[i][j] = String.valueOf(line.charAt(j));
                } else {
                    result[i][j] = " ";
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        String sentence = "El Amazonas es el rio mas largo de suramerica y el Magdalena es el mas largo que fluye enteramente en Colombia";
        int lineWidth = 16;
        String[][] wrappedLines = transformSentence(sentence, lineWidth);
        // Print del arreglo:
        for (int i = 0; i < wrappedLines.length; i++) {
            for (int j = 0; j < wrappedLines[i].length; j++) {
                System.out.print(wrappedLines[i][j]);
            }
            System.out.println();
        }
        System.out.println("================================");
        String sentence2 = "Mambrú se fue a la guerra que dolor que dolor que pena";
        int lineWidth2 = 10;
        String[][] wrappedLines2 = transformSentence(sentence2, lineWidth2);
        // Print del arreglo:
        for (int i = 0; i < wrappedLines2.length; i++) {
            for (int j = 0; j < wrappedLines2[i].length; j++) {
                System.out.print(wrappedLines2[i][j]);
            }
            System.out.println();
        }
        System.out.println("================================");
        String sentence3 = "Carito me habla en ingles qué bonito se le ve Carito me habla en ingles qué me dice yo no se";
        int lineWidth3 = 15;
        String[][] wrappedLines3 = transformSentence(sentence3, lineWidth3);
        // Print del arreglo:
        for (int i = 0; i < wrappedLines3.length; i++) {
            for (int j = 0; j < wrappedLines3[i].length; j++) {
                System.out.print(wrappedLines3[i][j]);
            }
            System.out.println();
        }
    }
}