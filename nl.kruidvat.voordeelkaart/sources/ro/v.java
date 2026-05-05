package ro;

import io.j0;
import java.io.Serializable;

/* JADX INFO: compiled from: PropertyMetadata.java */
/* JADX INFO: loaded from: classes4.dex */
public class v implements Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final v f66171h = new v(Boolean.TRUE, null, null, null, null, null, null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final v f66172i = new v(Boolean.FALSE, null, null, null, null, null, null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final v f66173j = new v(null, null, null, null, null, null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Boolean f66174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final String f66175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final Integer f66176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final String f66177d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final transient a f66178e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected j0 f66179f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected j0 f66180g;

    /* JADX INFO: compiled from: PropertyMetadata.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final yo.k f66181a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f66182b;

        protected a(yo.k kVar, boolean z11) {
            this.f66181a = kVar;
            this.f66182b = z11;
        }

        public static a a(yo.k kVar) {
            return new a(kVar, true);
        }

        public static a b(yo.k kVar) {
            return new a(kVar, false);
        }

        public static a c(yo.k kVar) {
            return new a(kVar, false);
        }
    }

    protected v(Boolean bool, String str, Integer num, String str2, a aVar, j0 j0Var, j0 j0Var2) {
        this.f66174a = bool;
        this.f66175b = str;
        this.f66176c = num;
        this.f66177d = (str2 == null || str2.isEmpty()) ? null : str2;
        this.f66178e = aVar;
        this.f66179f = j0Var;
        this.f66180g = j0Var2;
    }

    public static v a(Boolean bool, String str, Integer num, String str2) {
        return (str == null && num == null && str2 == null) ? bool == null ? f66173j : bool.booleanValue() ? f66171h : f66172i : new v(bool, str, num, str2, null, null, null);
    }

    public j0 b() {
        return this.f66180g;
    }

    public Integer c() {
        return this.f66176c;
    }

    public a d() {
        return this.f66178e;
    }

    public j0 e() {
        return this.f66179f;
    }

    public boolean f() {
        return this.f66176c != null;
    }

    public boolean g() {
        Boolean bool = this.f66174a;
        return bool != null && bool.booleanValue();
    }

    public v h(String str) {
        return new v(this.f66174a, str, this.f66176c, this.f66177d, this.f66178e, this.f66179f, this.f66180g);
    }

    public v i(a aVar) {
        return new v(this.f66174a, this.f66175b, this.f66176c, this.f66177d, aVar, this.f66179f, this.f66180g);
    }

    public v j(j0 j0Var, j0 j0Var2) {
        return new v(this.f66174a, this.f66175b, this.f66176c, this.f66177d, this.f66178e, j0Var, j0Var2);
    }
}
