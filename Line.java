package GraphImplementation;

public class Line {
   private int lineId;
    private int LineNo;
     private String name;

    public Line(int lineId, int LineNo, String name) {
        this.lineId = lineId;
        this.LineNo = LineNo;
        this.name = name;
    }
    public int getLineId() {
        return lineId;
    }
    public int getLineNo() {
        return LineNo;
    }
    public String getName() {
        return name;
    }
    public String toString() {
        return  "LineNo=" + LineNo + ", name=" + name + "]";
    }
}
