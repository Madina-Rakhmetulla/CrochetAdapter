public class Main {
    public static void main(String[] args) {
        KnittingNeedle needle = new KnittingNeedle();
        needle.stitch("Cable pattern");

        KnittingTool crochetTool = new CrochetAdapter(new Crochet());
        crochetTool.knit("Granny square");
    }
}