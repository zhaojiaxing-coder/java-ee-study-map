package T3;

import T2.Circle;
import T2.Point;

public class ColoredCircle extends Circle {
    private Color borderColor;
    private Color centerColor;

    public Color getBorderColor() {
        return borderColor;
    }

    public void setBorderColor(Color borderColor) {
        this.borderColor = borderColor;
    }

    public Color getCenterColor() {
        return centerColor;
    }

    public void setCenterColor(Color centerColor) {
        this.centerColor = centerColor;
    }

    public ColoredCircle(){
        super();//调用circle的空参构造
        this.centerColor = new Color(0, 0, 0);
        this.borderColor = new Color(0,0,0);
    }
    public ColoredCircle(Point center,int radius){
        super(center,radius);//调用circle的带参构造
        this.borderColor = new Color(0,0,0);
        this.centerColor = new Color(0,0,0);
    }

    public ColoredCircle(Color borderColor, Color centerColor) {
        super();
        this.borderColor = borderColor;
        this.centerColor = centerColor;
    }

    public ColoredCircle(Point c, int r, Color borderColor, Color centerColor) {
        super(c, r);
        this.borderColor = borderColor;
        this.centerColor = centerColor;
    }

//    @Override
//    public int relation(Circle c) {
//       int r = super.relation(c);
//       if (c instanceof ColoredCircle) {
//           ColoredCircle cc = (ColoredCircle) c;
//           if (r == 0 && this.centerColor.equals(cc.centerColor) && this.borderColor.equals(cc.borderColor)) {
//               return 0;
//           }else return 1;
//       }else return -1;
    public String describeRelation(Circle c) {
        int relationCode = super.relation(c);
        if (c instanceof ColoredCircle) {
            ColoredCircle cc = (ColoredCircle) c;
            switch (relationCode) {
                case 0:
                    if (this.centerColor.equals(cc.getCenterColor()) && this.borderColor.equals(cc.getBorderColor())) {
                        return "同一带颜色的圆";
                    } else {
                        return "同心带颜色的圆";
                    }
                case 1:
                    return "同心圆";
                case 2:
                    return "相交";
                case 3:
                    return "分离";
                case 4:
                    return "包含";
                default:
                    return "未知关系";
            }
        } else {
            // 处理与普通圆的关系
            switch (relationCode) {
                case 0:
                    return "同一圆";
                case 1:
                    return "同心圆";
                case 2:
                    return "相交";
                case 3:
                    return "分离";
                case 4:
                    return "包含";
                default:
                    return "未知关系";
            }
        }
    }
}


