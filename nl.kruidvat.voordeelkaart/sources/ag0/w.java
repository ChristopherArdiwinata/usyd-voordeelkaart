package ag0;

/* JADX INFO: loaded from: classes6.dex */
public class w extends z {
    public w() {
        super(3);
    }

    @Override // ti0.i
    public boolean W0(Object obj) {
        return obj instanceof x;
    }

    public Object clone() {
        return new w();
    }

    public boolean equals(Object obj) {
        return obj instanceof w;
    }

    public int hashCode() {
        return 3;
    }
}
