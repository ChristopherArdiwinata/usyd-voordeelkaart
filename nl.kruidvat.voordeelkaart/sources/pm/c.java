package pm;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: AnimatableGradientColorValue.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends p<qm.d, qm.d> {
    public c(List<wm.a<qm.d>> list) {
        super(d(list));
    }

    private static wm.a<qm.d> c(wm.a<qm.d> aVar) {
        qm.d dVar = aVar.f84319b;
        qm.d dVar2 = aVar.f84320c;
        if (dVar == null || dVar2 == null || dVar.e().length == dVar2.e().length) {
            return aVar;
        }
        float[] fArrE = e(dVar.e(), dVar2.e());
        return aVar.b(dVar.b(fArrE), dVar2.b(fArrE));
    }

    private static List<wm.a<qm.d>> d(List<wm.a<qm.d>> list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            list.set(i11, c(list.get(i11)));
        }
        return list;
    }

    static float[] e(float[] fArr, float[] fArr2) {
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
        System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
        Arrays.sort(fArr3);
        float f11 = Float.NaN;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            float f12 = fArr3[i12];
            if (f12 != f11) {
                fArr3[i11] = f12;
                i11++;
                f11 = fArr3[i12];
            }
        }
        return Arrays.copyOfRange(fArr3, 0, i11);
    }

    @Override // pm.o
    public km.a<qm.d, qm.d> a() {
        return new km.e(this.f61661a);
    }

    @Override // pm.p, pm.o
    public /* bridge */ /* synthetic */ List b() {
        return super.b();
    }

    @Override // pm.p, pm.o
    public /* bridge */ /* synthetic */ boolean g() {
        return super.g();
    }

    @Override // pm.p
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
