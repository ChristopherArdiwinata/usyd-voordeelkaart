package wo;

import com.fasterxml.jackson.databind.JsonMappingException;
import java.io.IOException;

/* JADX INFO: compiled from: StackTraceElementDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class a0 extends g0<StackTraceElement> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final ro.l<?> f84357e;

    /* JADX INFO: compiled from: StackTraceElementDeserializer.java */
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f84359b;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f84363f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public String f84364g;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f84358a = "";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f84360c = "";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f84361d = "";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f84362e = -1;
    }

    @Deprecated
    public a0() {
        this(null);
    }

    public static ro.l<?> T0(ro.g gVar) throws JsonMappingException {
        return gVar == null ? new a0() : new a0(gVar.L(gVar.C(a.class)));
    }

    protected StackTraceElement U0(ro.g gVar, String str, String str2, String str3, int i11, String str4, String str5, String str6) {
        return new StackTraceElement(str, str2, str3, i11);
    }

    protected StackTraceElement V0(ro.g gVar, a aVar) {
        return U0(gVar, aVar.f84358a, aVar.f84361d, aVar.f84360c, aVar.f84362e, aVar.f84363f, aVar.f84364g, aVar.f84359b);
    }

    @Override // ro.l
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public StackTraceElement e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        com.fasterxml.jackson.core.i iVarZ = gVar.z();
        if (iVarZ == com.fasterxml.jackson.core.i.START_OBJECT || iVarZ == com.fasterxml.jackson.core.i.FIELD_NAME) {
            ro.l<?> lVar = this.f84357e;
            return V0(gVar2, lVar == null ? (a) gVar2.A0(gVar, a.class) : (a) lVar.e(gVar, gVar2));
        }
        if (iVarZ != com.fasterxml.jackson.core.i.START_ARRAY || !gVar2.t0(ro.h.UNWRAP_SINGLE_VALUE_ARRAYS)) {
            return (StackTraceElement) gVar2.g0(this.f84370a, gVar);
        }
        gVar.p2();
        StackTraceElement stackTraceElementE = e(gVar, gVar2);
        if (gVar.p2() != com.fasterxml.jackson.core.i.END_ARRAY) {
            O0(gVar, gVar2);
        }
        return stackTraceElementE;
    }

    protected a0(ro.l<?> lVar) {
        super((Class<?>) StackTraceElement.class);
        this.f84357e = lVar;
    }
}
