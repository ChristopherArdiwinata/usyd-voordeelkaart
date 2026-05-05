package vo;

import com.fasterxml.jackson.databind.JsonMappingException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: PropertyBasedCreator.java */
/* JADX INFO: loaded from: classes4.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final int f81473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final uo.w f81474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final HashMap<String, uo.u> f81475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final uo.u[] f81476d;

    /* JADX INFO: compiled from: PropertyBasedCreator.java */
    static class a extends HashMap<String, uo.u> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final Locale f81477a;

        public a(Locale locale) {
            this.f81477a = locale;
        }

        public static a b(Locale locale) {
            return new a(locale);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public uo.u get(Object obj) {
            return (uo.u) super.get(((String) obj).toLowerCase(this.f81477a));
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public uo.u put(String str, uo.u uVar) {
            return (uo.u) super.put(str.toLowerCase(this.f81477a), uVar);
        }
    }

    protected v(ro.g gVar, uo.w wVar, uo.u[] uVarArr, boolean z11, boolean z12) {
        this.f81474b = wVar;
        if (z11) {
            this.f81475c = a.b(gVar.k().v());
        } else {
            this.f81475c = new HashMap<>();
        }
        int length = uVarArr.length;
        this.f81473a = length;
        this.f81476d = new uo.u[length];
        if (z12) {
            ro.f fVarK = gVar.k();
            for (uo.u uVar : uVarArr) {
                if (!uVar.B()) {
                    List<ro.w> listD = uVar.d(fVarK);
                    if (!listD.isEmpty()) {
                        Iterator<ro.w> it = listD.iterator();
                        while (it.hasNext()) {
                            this.f81475c.put(it.next().c(), uVar);
                        }
                    }
                }
            }
        }
        for (int i11 = 0; i11 < length; i11++) {
            uo.u uVar2 = uVarArr[i11];
            this.f81476d[i11] = uVar2;
            if (!uVar2.B()) {
                this.f81475c.put(uVar2.getName(), uVar2);
            }
        }
    }

    public static v b(ro.g gVar, uo.w wVar, uo.u[] uVarArr, c cVar) throws JsonMappingException {
        int length = uVarArr.length;
        uo.u[] uVarArr2 = new uo.u[length];
        for (int i11 = 0; i11 < length; i11++) {
            uo.u uVarN = uVarArr[i11];
            if (!uVarN.y() && !uVarN.C()) {
                uVarN = uVarN.N(gVar.I(uVarN.getType(), uVarN));
            }
            uVarArr2[i11] = uVarN;
        }
        return new v(gVar, wVar, uVarArr2, cVar.r(), true);
    }

    public static v c(ro.g gVar, uo.w wVar, uo.u[] uVarArr, boolean z11) throws JsonMappingException {
        int length = uVarArr.length;
        uo.u[] uVarArr2 = new uo.u[length];
        for (int i11 = 0; i11 < length; i11++) {
            uo.u uVarN = uVarArr[i11];
            if (!uVarN.y()) {
                uVarN = uVarN.N(gVar.I(uVarN.getType(), uVarN));
            }
            uVarArr2[i11] = uVarN;
        }
        return new v(gVar, wVar, uVarArr2, z11, false);
    }

    public Object a(ro.g gVar, y yVar) throws IOException {
        Object objU = this.f81474b.u(gVar, this.f81476d, yVar);
        if (objU == null) {
            return objU;
        }
        Object objH = yVar.h(gVar, objU);
        for (x xVarF = yVar.f(); xVarF != null; xVarF = xVarF.f81478a) {
            xVarF.a(objH);
        }
        return objH;
    }

    public uo.u d(String str) {
        return this.f81475c.get(str);
    }

    public y e(com.fasterxml.jackson.core.g gVar, ro.g gVar2, s sVar) {
        return new y(gVar, gVar2, this.f81473a, sVar);
    }
}
