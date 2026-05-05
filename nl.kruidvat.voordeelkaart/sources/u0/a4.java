package u0;

import android.util.Size;
import i1.SurfaceConfig;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: GuaranteedConfigurationsUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class a4 {
    private static List<i1.l2> a(SurfaceConfig.b bVar, SurfaceConfig.b bVar2) {
        ArrayList arrayList = new ArrayList();
        SurfaceConfig.d dVar = SurfaceConfig.d.PRIV;
        arrayList.add(new i1.l2(SurfaceConfig.c(dVar, bVar), SurfaceConfig.c(SurfaceConfig.d.JPEG, bVar2)));
        arrayList.add(new i1.l2(SurfaceConfig.c(dVar, bVar), SurfaceConfig.c(SurfaceConfig.d.JPEG_R, bVar2)));
        return arrayList;
    }

    public static List<i1.l2> b(Size size, i1.n2 n2Var) {
        ArrayList arrayList = new ArrayList();
        SurfaceConfig surfaceConfigK = SurfaceConfig.k(34, size, n2Var);
        i1.l2 l2Var = new i1.l2();
        l2Var.a(surfaceConfigK);
        arrayList.add(l2Var);
        i1.l2 l2Var2 = new i1.l2();
        l2Var2.a(surfaceConfigK);
        l2Var2.a(surfaceConfigK);
        arrayList.add(l2Var2);
        return arrayList;
    }

    public static List<i1.l2> c() {
        ArrayList arrayList = new ArrayList();
        SurfaceConfig.d dVar = SurfaceConfig.d.PRIV;
        SurfaceConfig.b bVar = SurfaceConfig.b.S1080P_16_9;
        arrayList.add(new i1.l2(SurfaceConfig.c(dVar, bVar)));
        SurfaceConfig.b bVar2 = SurfaceConfig.b.S720P_16_9;
        arrayList.add(new i1.l2(SurfaceConfig.c(dVar, bVar2)));
        SurfaceConfig.b bVar3 = SurfaceConfig.b.MAXIMUM_16_9;
        arrayList.addAll(a(bVar, bVar3));
        SurfaceConfig.b bVar4 = SurfaceConfig.b.UHD;
        arrayList.addAll(a(bVar, bVar4));
        arrayList.addAll(a(bVar, SurfaceConfig.b.S1440P_16_9));
        arrayList.addAll(a(bVar, bVar));
        arrayList.addAll(a(bVar2, bVar3));
        arrayList.addAll(a(bVar2, bVar4));
        arrayList.addAll(a(bVar2, bVar));
        SurfaceConfig.b bVar5 = SurfaceConfig.b.X_VGA;
        SurfaceConfig.b bVar6 = SurfaceConfig.b.MAXIMUM_4_3;
        arrayList.addAll(a(bVar5, bVar6));
        arrayList.addAll(a(SurfaceConfig.b.S1080P_4_3, bVar6));
        return arrayList;
    }

    public static List<i1.l2> d(int i11, boolean z11, boolean z12) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(i());
        if (i11 == 0 || i11 == 4 || i11 == 1 || i11 == 3) {
            arrayList.addAll(k());
        }
        if (i11 == 1 || i11 == 3) {
            arrayList.addAll(h());
        }
        if (z11) {
            arrayList.addAll(m());
        }
        if (z12 && i11 == 0) {
            arrayList.addAll(f());
        }
        if (i11 == 3) {
            arrayList.addAll(j());
        }
        return arrayList;
    }

    public static List<i1.l2> e() {
        ArrayList arrayList = new ArrayList();
        i1.l2 l2Var = new i1.l2();
        SurfaceConfig.d dVar = SurfaceConfig.d.PRIV;
        SurfaceConfig.b bVar = SurfaceConfig.b.MAXIMUM;
        l2Var.a(SurfaceConfig.c(dVar, bVar));
        arrayList.add(l2Var);
        i1.l2 l2Var2 = new i1.l2();
        SurfaceConfig.d dVar2 = SurfaceConfig.d.YUV;
        l2Var2.a(SurfaceConfig.c(dVar2, bVar));
        arrayList.add(l2Var2);
        i1.l2 l2Var3 = new i1.l2();
        SurfaceConfig.b bVar2 = SurfaceConfig.b.PREVIEW;
        l2Var3.a(SurfaceConfig.c(dVar, bVar2));
        SurfaceConfig.d dVar3 = SurfaceConfig.d.JPEG;
        l2Var3.a(SurfaceConfig.c(dVar3, bVar));
        arrayList.add(l2Var3);
        i1.l2 l2Var4 = new i1.l2();
        l2Var4.a(SurfaceConfig.c(dVar, bVar2));
        l2Var4.a(SurfaceConfig.c(dVar2, bVar));
        arrayList.add(l2Var4);
        i1.l2 l2Var5 = new i1.l2();
        l2Var5.a(SurfaceConfig.c(dVar2, bVar2));
        l2Var5.a(SurfaceConfig.c(dVar2, bVar));
        arrayList.add(l2Var5);
        i1.l2 l2Var6 = new i1.l2();
        l2Var6.a(SurfaceConfig.c(dVar, bVar2));
        SurfaceConfig.b bVar3 = SurfaceConfig.b.RECORD;
        l2Var6.a(SurfaceConfig.c(dVar, bVar3));
        arrayList.add(l2Var6);
        i1.l2 l2Var7 = new i1.l2();
        l2Var7.a(SurfaceConfig.c(dVar, bVar2));
        l2Var7.a(SurfaceConfig.c(dVar, bVar3));
        l2Var7.a(SurfaceConfig.c(dVar2, bVar3));
        arrayList.add(l2Var7);
        i1.l2 l2Var8 = new i1.l2();
        l2Var8.a(SurfaceConfig.c(dVar, bVar2));
        l2Var8.a(SurfaceConfig.c(dVar, bVar3));
        l2Var8.a(SurfaceConfig.c(dVar3, bVar3));
        arrayList.add(l2Var8);
        return arrayList;
    }

    public static List<i1.l2> f() {
        ArrayList arrayList = new ArrayList();
        i1.l2 l2Var = new i1.l2();
        SurfaceConfig.d dVar = SurfaceConfig.d.PRIV;
        SurfaceConfig.b bVar = SurfaceConfig.b.PREVIEW;
        l2Var.a(SurfaceConfig.c(dVar, bVar));
        SurfaceConfig.b bVar2 = SurfaceConfig.b.MAXIMUM;
        l2Var.a(SurfaceConfig.c(dVar, bVar2));
        arrayList.add(l2Var);
        i1.l2 l2Var2 = new i1.l2();
        l2Var2.a(SurfaceConfig.c(dVar, bVar));
        SurfaceConfig.d dVar2 = SurfaceConfig.d.YUV;
        l2Var2.a(SurfaceConfig.c(dVar2, bVar2));
        arrayList.add(l2Var2);
        i1.l2 l2Var3 = new i1.l2();
        l2Var3.a(SurfaceConfig.c(dVar2, bVar));
        l2Var3.a(SurfaceConfig.c(dVar2, bVar2));
        arrayList.add(l2Var3);
        return arrayList;
    }

    public static List<i1.l2> g() {
        ArrayList arrayList = new ArrayList();
        i1.l2 l2Var = new i1.l2();
        SurfaceConfig.d dVar = SurfaceConfig.d.YUV;
        SurfaceConfig.b bVar = SurfaceConfig.b.S1440P_4_3;
        l2Var.a(SurfaceConfig.c(dVar, bVar));
        arrayList.add(l2Var);
        i1.l2 l2Var2 = new i1.l2();
        SurfaceConfig.d dVar2 = SurfaceConfig.d.PRIV;
        l2Var2.a(SurfaceConfig.c(dVar2, bVar));
        arrayList.add(l2Var2);
        i1.l2 l2Var3 = new i1.l2();
        SurfaceConfig.d dVar3 = SurfaceConfig.d.JPEG;
        l2Var3.a(SurfaceConfig.c(dVar3, bVar));
        arrayList.add(l2Var3);
        i1.l2 l2Var4 = new i1.l2();
        SurfaceConfig.b bVar2 = SurfaceConfig.b.S720P_16_9;
        l2Var4.a(SurfaceConfig.c(dVar, bVar2));
        l2Var4.a(SurfaceConfig.c(dVar3, bVar));
        arrayList.add(l2Var4);
        i1.l2 l2Var5 = new i1.l2();
        l2Var5.a(SurfaceConfig.c(dVar2, bVar2));
        l2Var5.a(SurfaceConfig.c(dVar3, bVar));
        arrayList.add(l2Var5);
        i1.l2 l2Var6 = new i1.l2();
        l2Var6.a(SurfaceConfig.c(dVar, bVar2));
        l2Var6.a(SurfaceConfig.c(dVar, bVar));
        arrayList.add(l2Var6);
        i1.l2 l2Var7 = new i1.l2();
        l2Var7.a(SurfaceConfig.c(dVar, bVar2));
        l2Var7.a(SurfaceConfig.c(dVar2, bVar));
        arrayList.add(l2Var7);
        i1.l2 l2Var8 = new i1.l2();
        l2Var8.a(SurfaceConfig.c(dVar2, bVar2));
        l2Var8.a(SurfaceConfig.c(dVar, bVar));
        arrayList.add(l2Var8);
        i1.l2 l2Var9 = new i1.l2();
        l2Var9.a(SurfaceConfig.c(dVar2, bVar2));
        l2Var9.a(SurfaceConfig.c(dVar2, bVar));
        arrayList.add(l2Var9);
        return arrayList;
    }

    public static List<i1.l2> h() {
        ArrayList arrayList = new ArrayList();
        i1.l2 l2Var = new i1.l2();
        SurfaceConfig.d dVar = SurfaceConfig.d.PRIV;
        SurfaceConfig.b bVar = SurfaceConfig.b.PREVIEW;
        l2Var.a(SurfaceConfig.c(dVar, bVar));
        SurfaceConfig.b bVar2 = SurfaceConfig.b.MAXIMUM;
        l2Var.a(SurfaceConfig.c(dVar, bVar2));
        arrayList.add(l2Var);
        i1.l2 l2Var2 = new i1.l2();
        l2Var2.a(SurfaceConfig.c(dVar, bVar));
        SurfaceConfig.d dVar2 = SurfaceConfig.d.YUV;
        l2Var2.a(SurfaceConfig.c(dVar2, bVar2));
        arrayList.add(l2Var2);
        i1.l2 l2Var3 = new i1.l2();
        l2Var3.a(SurfaceConfig.c(dVar2, bVar));
        l2Var3.a(SurfaceConfig.c(dVar2, bVar2));
        arrayList.add(l2Var3);
        i1.l2 l2Var4 = new i1.l2();
        l2Var4.a(SurfaceConfig.c(dVar, bVar));
        l2Var4.a(SurfaceConfig.c(dVar, bVar));
        l2Var4.a(SurfaceConfig.c(SurfaceConfig.d.JPEG, bVar2));
        arrayList.add(l2Var4);
        i1.l2 l2Var5 = new i1.l2();
        SurfaceConfig.b bVar3 = SurfaceConfig.b.VGA;
        l2Var5.a(SurfaceConfig.c(dVar2, bVar3));
        l2Var5.a(SurfaceConfig.c(dVar, bVar));
        l2Var5.a(SurfaceConfig.c(dVar2, bVar2));
        arrayList.add(l2Var5);
        i1.l2 l2Var6 = new i1.l2();
        l2Var6.a(SurfaceConfig.c(dVar2, bVar3));
        l2Var6.a(SurfaceConfig.c(dVar2, bVar));
        l2Var6.a(SurfaceConfig.c(dVar2, bVar2));
        arrayList.add(l2Var6);
        return arrayList;
    }

    public static List<i1.l2> i() {
        ArrayList arrayList = new ArrayList();
        i1.l2 l2Var = new i1.l2();
        SurfaceConfig.d dVar = SurfaceConfig.d.PRIV;
        SurfaceConfig.b bVar = SurfaceConfig.b.MAXIMUM;
        l2Var.a(SurfaceConfig.c(dVar, bVar));
        arrayList.add(l2Var);
        i1.l2 l2Var2 = new i1.l2();
        SurfaceConfig.d dVar2 = SurfaceConfig.d.JPEG;
        l2Var2.a(SurfaceConfig.c(dVar2, bVar));
        arrayList.add(l2Var2);
        i1.l2 l2Var3 = new i1.l2();
        SurfaceConfig.d dVar3 = SurfaceConfig.d.YUV;
        l2Var3.a(SurfaceConfig.c(dVar3, bVar));
        arrayList.add(l2Var3);
        i1.l2 l2Var4 = new i1.l2();
        SurfaceConfig.b bVar2 = SurfaceConfig.b.PREVIEW;
        l2Var4.a(SurfaceConfig.c(dVar, bVar2));
        l2Var4.a(SurfaceConfig.c(dVar2, bVar));
        arrayList.add(l2Var4);
        i1.l2 l2Var5 = new i1.l2();
        l2Var5.a(SurfaceConfig.c(dVar3, bVar2));
        l2Var5.a(SurfaceConfig.c(dVar2, bVar));
        arrayList.add(l2Var5);
        i1.l2 l2Var6 = new i1.l2();
        l2Var6.a(SurfaceConfig.c(dVar, bVar2));
        l2Var6.a(SurfaceConfig.c(dVar, bVar2));
        arrayList.add(l2Var6);
        i1.l2 l2Var7 = new i1.l2();
        l2Var7.a(SurfaceConfig.c(dVar, bVar2));
        l2Var7.a(SurfaceConfig.c(dVar3, bVar2));
        arrayList.add(l2Var7);
        i1.l2 l2Var8 = new i1.l2();
        l2Var8.a(SurfaceConfig.c(dVar, bVar2));
        l2Var8.a(SurfaceConfig.c(dVar3, bVar2));
        l2Var8.a(SurfaceConfig.c(dVar2, bVar));
        arrayList.add(l2Var8);
        return arrayList;
    }

    public static List<i1.l2> j() {
        ArrayList arrayList = new ArrayList();
        i1.l2 l2Var = new i1.l2();
        SurfaceConfig.d dVar = SurfaceConfig.d.PRIV;
        SurfaceConfig.b bVar = SurfaceConfig.b.PREVIEW;
        l2Var.a(SurfaceConfig.c(dVar, bVar));
        SurfaceConfig.b bVar2 = SurfaceConfig.b.VGA;
        l2Var.a(SurfaceConfig.c(dVar, bVar2));
        SurfaceConfig.d dVar2 = SurfaceConfig.d.YUV;
        SurfaceConfig.b bVar3 = SurfaceConfig.b.MAXIMUM;
        l2Var.a(SurfaceConfig.c(dVar2, bVar3));
        SurfaceConfig.d dVar3 = SurfaceConfig.d.RAW;
        l2Var.a(SurfaceConfig.c(dVar3, bVar3));
        arrayList.add(l2Var);
        i1.l2 l2Var2 = new i1.l2();
        l2Var2.a(SurfaceConfig.c(dVar, bVar));
        l2Var2.a(SurfaceConfig.c(dVar, bVar2));
        l2Var2.a(SurfaceConfig.c(SurfaceConfig.d.JPEG, bVar3));
        l2Var2.a(SurfaceConfig.c(dVar3, bVar3));
        arrayList.add(l2Var2);
        return arrayList;
    }

    public static List<i1.l2> k() {
        ArrayList arrayList = new ArrayList();
        i1.l2 l2Var = new i1.l2();
        SurfaceConfig.d dVar = SurfaceConfig.d.PRIV;
        SurfaceConfig.b bVar = SurfaceConfig.b.PREVIEW;
        l2Var.a(SurfaceConfig.c(dVar, bVar));
        SurfaceConfig.b bVar2 = SurfaceConfig.b.RECORD;
        l2Var.a(SurfaceConfig.c(dVar, bVar2));
        arrayList.add(l2Var);
        i1.l2 l2Var2 = new i1.l2();
        l2Var2.a(SurfaceConfig.c(dVar, bVar));
        SurfaceConfig.d dVar2 = SurfaceConfig.d.YUV;
        l2Var2.a(SurfaceConfig.c(dVar2, bVar2));
        arrayList.add(l2Var2);
        i1.l2 l2Var3 = new i1.l2();
        l2Var3.a(SurfaceConfig.c(dVar2, bVar));
        l2Var3.a(SurfaceConfig.c(dVar2, bVar2));
        arrayList.add(l2Var3);
        i1.l2 l2Var4 = new i1.l2();
        l2Var4.a(SurfaceConfig.c(dVar, bVar));
        l2Var4.a(SurfaceConfig.c(dVar, bVar2));
        SurfaceConfig.d dVar3 = SurfaceConfig.d.JPEG;
        l2Var4.a(SurfaceConfig.c(dVar3, bVar2));
        arrayList.add(l2Var4);
        i1.l2 l2Var5 = new i1.l2();
        l2Var5.a(SurfaceConfig.c(dVar, bVar));
        l2Var5.a(SurfaceConfig.c(dVar2, bVar2));
        l2Var5.a(SurfaceConfig.c(dVar3, bVar2));
        arrayList.add(l2Var5);
        i1.l2 l2Var6 = new i1.l2();
        l2Var6.a(SurfaceConfig.c(dVar2, bVar));
        l2Var6.a(SurfaceConfig.c(dVar2, bVar));
        l2Var6.a(SurfaceConfig.c(dVar3, SurfaceConfig.b.MAXIMUM));
        arrayList.add(l2Var6);
        return arrayList;
    }

    public static List<i1.l2> l() {
        ArrayList arrayList = new ArrayList();
        i1.l2 l2Var = new i1.l2();
        SurfaceConfig.d dVar = SurfaceConfig.d.PRIV;
        SurfaceConfig.b bVar = SurfaceConfig.b.S1440P_4_3;
        l2Var.a(SurfaceConfig.c(dVar, bVar));
        arrayList.add(l2Var);
        i1.l2 l2Var2 = new i1.l2();
        SurfaceConfig.d dVar2 = SurfaceConfig.d.YUV;
        l2Var2.a(SurfaceConfig.c(dVar2, bVar));
        arrayList.add(l2Var2);
        i1.l2 l2Var3 = new i1.l2();
        l2Var3.a(SurfaceConfig.c(dVar, bVar));
        SurfaceConfig.d dVar3 = SurfaceConfig.d.JPEG;
        SurfaceConfig.b bVar2 = SurfaceConfig.b.MAXIMUM;
        l2Var3.a(SurfaceConfig.c(dVar3, bVar2));
        arrayList.add(l2Var3);
        i1.l2 l2Var4 = new i1.l2();
        l2Var4.a(SurfaceConfig.c(dVar2, bVar));
        l2Var4.a(SurfaceConfig.c(dVar3, bVar2));
        arrayList.add(l2Var4);
        i1.l2 l2Var5 = new i1.l2();
        l2Var5.a(SurfaceConfig.c(dVar, bVar));
        l2Var5.a(SurfaceConfig.c(dVar2, bVar2));
        arrayList.add(l2Var5);
        i1.l2 l2Var6 = new i1.l2();
        l2Var6.a(SurfaceConfig.c(dVar2, bVar));
        l2Var6.a(SurfaceConfig.c(dVar2, bVar2));
        arrayList.add(l2Var6);
        i1.l2 l2Var7 = new i1.l2();
        SurfaceConfig.b bVar3 = SurfaceConfig.b.PREVIEW;
        l2Var7.a(SurfaceConfig.c(dVar, bVar3));
        l2Var7.a(SurfaceConfig.c(dVar, bVar));
        arrayList.add(l2Var7);
        i1.l2 l2Var8 = new i1.l2();
        l2Var8.a(SurfaceConfig.c(dVar2, bVar3));
        l2Var8.a(SurfaceConfig.c(dVar, bVar));
        arrayList.add(l2Var8);
        i1.l2 l2Var9 = new i1.l2();
        l2Var9.a(SurfaceConfig.c(dVar, bVar3));
        l2Var9.a(SurfaceConfig.c(dVar2, bVar));
        arrayList.add(l2Var9);
        i1.l2 l2Var10 = new i1.l2();
        l2Var10.a(SurfaceConfig.c(dVar2, bVar3));
        l2Var10.a(SurfaceConfig.c(dVar2, bVar));
        arrayList.add(l2Var10);
        return arrayList;
    }

    public static List<i1.l2> m() {
        ArrayList arrayList = new ArrayList();
        i1.l2 l2Var = new i1.l2();
        SurfaceConfig.d dVar = SurfaceConfig.d.RAW;
        SurfaceConfig.b bVar = SurfaceConfig.b.MAXIMUM;
        l2Var.a(SurfaceConfig.c(dVar, bVar));
        arrayList.add(l2Var);
        i1.l2 l2Var2 = new i1.l2();
        SurfaceConfig.d dVar2 = SurfaceConfig.d.PRIV;
        SurfaceConfig.b bVar2 = SurfaceConfig.b.PREVIEW;
        l2Var2.a(SurfaceConfig.c(dVar2, bVar2));
        l2Var2.a(SurfaceConfig.c(dVar, bVar));
        arrayList.add(l2Var2);
        i1.l2 l2Var3 = new i1.l2();
        SurfaceConfig.d dVar3 = SurfaceConfig.d.YUV;
        l2Var3.a(SurfaceConfig.c(dVar3, bVar2));
        l2Var3.a(SurfaceConfig.c(dVar, bVar));
        arrayList.add(l2Var3);
        i1.l2 l2Var4 = new i1.l2();
        l2Var4.a(SurfaceConfig.c(dVar2, bVar2));
        l2Var4.a(SurfaceConfig.c(dVar2, bVar2));
        l2Var4.a(SurfaceConfig.c(dVar, bVar));
        arrayList.add(l2Var4);
        i1.l2 l2Var5 = new i1.l2();
        l2Var5.a(SurfaceConfig.c(dVar2, bVar2));
        l2Var5.a(SurfaceConfig.c(dVar3, bVar2));
        l2Var5.a(SurfaceConfig.c(dVar, bVar));
        arrayList.add(l2Var5);
        i1.l2 l2Var6 = new i1.l2();
        l2Var6.a(SurfaceConfig.c(dVar3, bVar2));
        l2Var6.a(SurfaceConfig.c(dVar3, bVar2));
        l2Var6.a(SurfaceConfig.c(dVar, bVar));
        arrayList.add(l2Var6);
        i1.l2 l2Var7 = new i1.l2();
        l2Var7.a(SurfaceConfig.c(dVar2, bVar2));
        SurfaceConfig.d dVar4 = SurfaceConfig.d.JPEG;
        l2Var7.a(SurfaceConfig.c(dVar4, bVar));
        l2Var7.a(SurfaceConfig.c(dVar, bVar));
        arrayList.add(l2Var7);
        i1.l2 l2Var8 = new i1.l2();
        l2Var8.a(SurfaceConfig.c(dVar3, bVar2));
        l2Var8.a(SurfaceConfig.c(dVar4, bVar));
        l2Var8.a(SurfaceConfig.c(dVar, bVar));
        arrayList.add(l2Var8);
        return arrayList;
    }

    public static List<i1.l2> n() {
        ArrayList arrayList = new ArrayList();
        i1.l2 l2Var = new i1.l2();
        SurfaceConfig.d dVar = SurfaceConfig.d.PRIV;
        SurfaceConfig.b bVar = SurfaceConfig.b.S1440P_4_3;
        i1.k2 k2Var = i1.k2.PREVIEW_VIDEO_STILL;
        l2Var.a(SurfaceConfig.d(dVar, bVar, k2Var));
        arrayList.add(l2Var);
        i1.l2 l2Var2 = new i1.l2();
        SurfaceConfig.d dVar2 = SurfaceConfig.d.YUV;
        l2Var2.a(SurfaceConfig.d(dVar2, bVar, k2Var));
        arrayList.add(l2Var2);
        i1.l2 l2Var3 = new i1.l2();
        SurfaceConfig.b bVar2 = SurfaceConfig.b.RECORD;
        i1.k2 k2Var2 = i1.k2.VIDEO_RECORD;
        l2Var3.a(SurfaceConfig.d(dVar, bVar2, k2Var2));
        arrayList.add(l2Var3);
        i1.l2 l2Var4 = new i1.l2();
        l2Var4.a(SurfaceConfig.d(dVar2, bVar2, k2Var2));
        arrayList.add(l2Var4);
        i1.l2 l2Var5 = new i1.l2();
        SurfaceConfig.d dVar3 = SurfaceConfig.d.JPEG;
        SurfaceConfig.b bVar3 = SurfaceConfig.b.MAXIMUM;
        i1.k2 k2Var3 = i1.k2.STILL_CAPTURE;
        l2Var5.a(SurfaceConfig.d(dVar3, bVar3, k2Var3));
        arrayList.add(l2Var5);
        i1.l2 l2Var6 = new i1.l2();
        l2Var6.a(SurfaceConfig.d(dVar2, bVar3, k2Var3));
        arrayList.add(l2Var6);
        i1.l2 l2Var7 = new i1.l2();
        SurfaceConfig.b bVar4 = SurfaceConfig.b.PREVIEW;
        i1.k2 k2Var4 = i1.k2.PREVIEW;
        l2Var7.a(SurfaceConfig.d(dVar, bVar4, k2Var4));
        l2Var7.a(SurfaceConfig.d(dVar3, bVar3, k2Var3));
        arrayList.add(l2Var7);
        i1.l2 l2Var8 = new i1.l2();
        l2Var8.a(SurfaceConfig.d(dVar, bVar4, k2Var4));
        l2Var8.a(SurfaceConfig.d(dVar2, bVar3, k2Var3));
        arrayList.add(l2Var8);
        i1.l2 l2Var9 = new i1.l2();
        l2Var9.a(SurfaceConfig.d(dVar, bVar4, k2Var4));
        l2Var9.a(SurfaceConfig.d(dVar, bVar2, k2Var2));
        arrayList.add(l2Var9);
        i1.l2 l2Var10 = new i1.l2();
        l2Var10.a(SurfaceConfig.d(dVar, bVar4, k2Var4));
        l2Var10.a(SurfaceConfig.d(dVar2, bVar2, k2Var2));
        arrayList.add(l2Var10);
        i1.l2 l2Var11 = new i1.l2();
        l2Var11.a(SurfaceConfig.d(dVar, bVar4, k2Var4));
        l2Var11.a(SurfaceConfig.d(dVar2, bVar4, k2Var4));
        arrayList.add(l2Var11);
        i1.l2 l2Var12 = new i1.l2();
        l2Var12.a(SurfaceConfig.d(dVar, bVar4, k2Var4));
        l2Var12.a(SurfaceConfig.d(dVar, bVar2, k2Var2));
        l2Var12.a(SurfaceConfig.d(dVar3, bVar2, k2Var3));
        arrayList.add(l2Var12);
        i1.l2 l2Var13 = new i1.l2();
        l2Var13.a(SurfaceConfig.d(dVar, bVar4, k2Var4));
        l2Var13.a(SurfaceConfig.d(dVar2, bVar2, k2Var2));
        l2Var13.a(SurfaceConfig.d(dVar3, bVar2, k2Var3));
        arrayList.add(l2Var13);
        i1.l2 l2Var14 = new i1.l2();
        l2Var14.a(SurfaceConfig.d(dVar, bVar4, k2Var4));
        l2Var14.a(SurfaceConfig.d(dVar2, bVar4, k2Var4));
        l2Var14.a(SurfaceConfig.d(dVar3, bVar3, k2Var3));
        arrayList.add(l2Var14);
        return arrayList;
    }

    public static List<i1.l2> o() {
        ArrayList arrayList = new ArrayList();
        i1.l2 l2Var = new i1.l2();
        SurfaceConfig.d dVar = SurfaceConfig.d.JPEG_R;
        SurfaceConfig.b bVar = SurfaceConfig.b.MAXIMUM;
        l2Var.a(SurfaceConfig.c(dVar, bVar));
        arrayList.add(l2Var);
        i1.l2 l2Var2 = new i1.l2();
        l2Var2.a(SurfaceConfig.c(SurfaceConfig.d.PRIV, SurfaceConfig.b.PREVIEW));
        l2Var2.a(SurfaceConfig.c(dVar, bVar));
        arrayList.add(l2Var2);
        return arrayList;
    }

    public static List<i1.l2> p() {
        ArrayList arrayList = new ArrayList();
        i1.l2 l2Var = new i1.l2();
        SurfaceConfig.d dVar = SurfaceConfig.d.YUV;
        SurfaceConfig.b bVar = SurfaceConfig.b.ULTRA_MAXIMUM;
        l2Var.a(SurfaceConfig.c(dVar, bVar));
        SurfaceConfig.d dVar2 = SurfaceConfig.d.PRIV;
        SurfaceConfig.b bVar2 = SurfaceConfig.b.PREVIEW;
        l2Var.a(SurfaceConfig.c(dVar2, bVar2));
        SurfaceConfig.b bVar3 = SurfaceConfig.b.RECORD;
        l2Var.a(SurfaceConfig.c(dVar2, bVar3));
        arrayList.add(l2Var);
        i1.l2 l2Var2 = new i1.l2();
        SurfaceConfig.d dVar3 = SurfaceConfig.d.JPEG;
        l2Var2.a(SurfaceConfig.c(dVar3, bVar));
        l2Var2.a(SurfaceConfig.c(dVar2, bVar2));
        l2Var2.a(SurfaceConfig.c(dVar2, bVar3));
        arrayList.add(l2Var2);
        i1.l2 l2Var3 = new i1.l2();
        SurfaceConfig.d dVar4 = SurfaceConfig.d.RAW;
        l2Var3.a(SurfaceConfig.c(dVar4, bVar));
        l2Var3.a(SurfaceConfig.c(dVar2, bVar2));
        l2Var3.a(SurfaceConfig.c(dVar2, bVar3));
        arrayList.add(l2Var3);
        i1.l2 l2Var4 = new i1.l2();
        l2Var4.a(SurfaceConfig.c(dVar, bVar));
        l2Var4.a(SurfaceConfig.c(dVar2, bVar2));
        SurfaceConfig.b bVar4 = SurfaceConfig.b.MAXIMUM;
        l2Var4.a(SurfaceConfig.c(dVar3, bVar4));
        arrayList.add(l2Var4);
        i1.l2 l2Var5 = new i1.l2();
        l2Var5.a(SurfaceConfig.c(dVar3, bVar));
        l2Var5.a(SurfaceConfig.c(dVar2, bVar2));
        l2Var5.a(SurfaceConfig.c(dVar3, bVar4));
        arrayList.add(l2Var5);
        i1.l2 l2Var6 = new i1.l2();
        l2Var6.a(SurfaceConfig.c(dVar4, bVar));
        l2Var6.a(SurfaceConfig.c(dVar2, bVar2));
        l2Var6.a(SurfaceConfig.c(dVar3, bVar4));
        arrayList.add(l2Var6);
        i1.l2 l2Var7 = new i1.l2();
        l2Var7.a(SurfaceConfig.c(dVar, bVar));
        l2Var7.a(SurfaceConfig.c(dVar2, bVar2));
        l2Var7.a(SurfaceConfig.c(dVar, bVar4));
        arrayList.add(l2Var7);
        i1.l2 l2Var8 = new i1.l2();
        l2Var8.a(SurfaceConfig.c(dVar3, bVar));
        l2Var8.a(SurfaceConfig.c(dVar2, bVar2));
        l2Var8.a(SurfaceConfig.c(dVar, bVar4));
        arrayList.add(l2Var8);
        i1.l2 l2Var9 = new i1.l2();
        l2Var9.a(SurfaceConfig.c(dVar4, bVar));
        l2Var9.a(SurfaceConfig.c(dVar2, bVar2));
        l2Var9.a(SurfaceConfig.c(dVar, bVar4));
        arrayList.add(l2Var9);
        i1.l2 l2Var10 = new i1.l2();
        l2Var10.a(SurfaceConfig.c(dVar, bVar));
        l2Var10.a(SurfaceConfig.c(dVar2, bVar2));
        l2Var10.a(SurfaceConfig.c(dVar4, bVar4));
        arrayList.add(l2Var10);
        i1.l2 l2Var11 = new i1.l2();
        l2Var11.a(SurfaceConfig.c(dVar3, bVar));
        l2Var11.a(SurfaceConfig.c(dVar2, bVar2));
        l2Var11.a(SurfaceConfig.c(dVar4, bVar4));
        arrayList.add(l2Var11);
        i1.l2 l2Var12 = new i1.l2();
        l2Var12.a(SurfaceConfig.c(dVar4, bVar));
        l2Var12.a(SurfaceConfig.c(dVar2, bVar2));
        l2Var12.a(SurfaceConfig.c(dVar4, bVar4));
        arrayList.add(l2Var12);
        return arrayList;
    }
}
