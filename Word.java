public class Word {

    private String word;
    private char[] progress;

    public Word(String word) {
        this.word = word;
        progress = new char[word.length()];

        for (int i = 0; i < progress.length; i++) {
            progress[i] = '_';
        }
    }

    public boolean guess(char letter) {
        boolean correct = false;

        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) == letter) {
                progress[i] = letter;
                correct = true;
            }
        }
        return correct;
    }

    public boolean isComplete() {
        for (char c : progress) {
            if (c == '_')
                return false;
        }
        return true;
    }

    public String getProgress() {
        return String.valueOf(progress);
    }

    public String getWord() {
        return word;
    }
}