public class CrochetAdapter implements KnittingTool {
    private final Crochet crochet;

    public CrochetAdapter(Crochet crochet) {
        this.crochet = crochet;
    }
    @Override
    public void knit(String pattern) {
        crochet.hook(pattern);
    }
}