package s20;

import g20.i;
import java.util.Arrays;

/* JADX INFO: compiled from: PDColor.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f67033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f67034b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f67035c;

    public a(float[] fArr, b bVar) {
        this.f67033a = (float[]) fArr.clone();
        this.f67035c = bVar;
    }

    public float[] a() {
        b bVar = this.f67035c;
        return bVar == null ? (float[]) this.f67033a.clone() : Arrays.copyOf(this.f67033a, bVar.b());
    }

    public g20.a b() {
        g20.a aVar = new g20.a();
        aVar.X1(this.f67033a);
        i iVar = this.f67034b;
        if (iVar != null) {
            aVar.A0(iVar);
        }
        return aVar;
    }

    public String toString() {
        return "PDColor{components=" + Arrays.toString(this.f67033a) + ", patternName=" + this.f67034b + "}";
    }
}
