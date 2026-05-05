package e30;

import com.adjust.sdk.Constants;
import io.grpc.internal.r0;
import io.grpc.internal.s2;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Headers.java */
/* JADX INFO: loaded from: classes5.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f30.d f24737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f30.d f24738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f30.d f24739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f30.d f24740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f30.d f24741e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f30.d f24742f;

    static {
        jf0.h hVar = f30.d.f27130g;
        f24737a = new f30.d(hVar, Constants.SCHEME);
        f24738b = new f30.d(hVar, "http");
        jf0.h hVar2 = f30.d.f27128e;
        f24739c = new f30.d(hVar2, "POST");
        f24740d = new f30.d(hVar2, "GET");
        f24741e = new f30.d(r0.f39445j.d(), "application/grpc");
        f24742f = new f30.d("te", "trailers");
    }

    private static List<f30.d> a(List<f30.d> list, io.grpc.r rVar) {
        byte[][] bArrD = s2.d(rVar);
        for (int i11 = 0; i11 < bArrD.length; i11 += 2) {
            jf0.h hVarX = jf0.h.x(bArrD[i11]);
            if (hVarX.F() != 0 && hVarX.i(0) != 58) {
                list.add(new f30.d(hVarX, jf0.h.x(bArrD[i11 + 1])));
            }
        }
        return list;
    }

    public static List<f30.d> b(io.grpc.r rVar, String str, String str2, String str3, boolean z11, boolean z12) {
        ct.o.o(rVar, "headers");
        ct.o.o(str, "defaultPath");
        ct.o.o(str2, "authority");
        c(rVar);
        ArrayList arrayList = new ArrayList(io.grpc.k.a(rVar) + 7);
        if (z12) {
            arrayList.add(f24738b);
        } else {
            arrayList.add(f24737a);
        }
        if (z11) {
            arrayList.add(f24740d);
        } else {
            arrayList.add(f24739c);
        }
        arrayList.add(new f30.d(f30.d.f27131h, str2));
        arrayList.add(new f30.d(f30.d.f27129f, str));
        arrayList.add(new f30.d(r0.f39447l.d(), str3));
        arrayList.add(f24741e);
        arrayList.add(f24742f);
        return a(arrayList, rVar);
    }

    private static void c(io.grpc.r rVar) {
        rVar.e(r0.f39445j);
        rVar.e(r0.f39446k);
        rVar.e(r0.f39447l);
    }
}
