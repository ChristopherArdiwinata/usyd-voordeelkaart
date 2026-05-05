package vo;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: PropertyValue.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f81478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f81479b;

    /* JADX INFO: compiled from: PropertyValue.java */
    static final class a extends x {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final uo.t f81480c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final String f81481d;

        public a(x xVar, Object obj, uo.t tVar, String str) {
            super(xVar, obj);
            this.f81480c = tVar;
            this.f81481d = str;
        }

        @Override // vo.x
        public void a(Object obj) throws IOException {
            this.f81480c.n(obj, this.f81481d, this.f81479b);
        }
    }

    /* JADX INFO: compiled from: PropertyValue.java */
    static final class b extends x {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Object f81482c;

        public b(x xVar, Object obj, Object obj2) {
            super(xVar, obj);
            this.f81482c = obj2;
        }

        @Override // vo.x
        public void a(Object obj) throws IOException {
            ((Map) obj).put(this.f81482c, this.f81479b);
        }
    }

    /* JADX INFO: compiled from: PropertyValue.java */
    static final class c extends x {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final uo.u f81483c;

        public c(x xVar, Object obj, uo.u uVar) {
            super(xVar, obj);
            this.f81483c = uVar;
        }

        @Override // vo.x
        public void a(Object obj) throws IOException {
            this.f81483c.E(obj, this.f81479b);
        }
    }

    protected x(x xVar, Object obj) {
        this.f81478a = xVar;
        this.f81479b = obj;
    }

    public abstract void a(Object obj) throws IOException;
}
