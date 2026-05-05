package ut;

import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import jt.k;

/* JADX INFO: compiled from: MonitoringKeysetInfo.java */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ut.a f76481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<C1154c> f76482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Integer f76483c;

    /* JADX INFO: compiled from: MonitoringKeysetInfo.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ArrayList<C1154c> f76484a = new ArrayList<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ut.a f76485b = ut.a.f76478b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f76486c = null;

        private boolean c(int i11) {
            Iterator<C1154c> it = this.f76484a.iterator();
            while (it.hasNext()) {
                if (it.next().a() == i11) {
                    return true;
                }
            }
            return false;
        }

        public b a(k kVar, int i11, String str, String str2) {
            ArrayList<C1154c> arrayList = this.f76484a;
            if (arrayList == null) {
                throw new IllegalStateException("addEntry cannot be called after build()");
            }
            arrayList.add(new C1154c(kVar, i11, str, str2));
            return this;
        }

        public c b() throws GeneralSecurityException {
            if (this.f76484a == null) {
                throw new IllegalStateException("cannot call build() twice");
            }
            Integer num = this.f76486c;
            if (num != null && !c(num.intValue())) {
                throw new GeneralSecurityException("primary key ID is not present in entries");
            }
            c cVar = new c(this.f76485b, Collections.unmodifiableList(this.f76484a), this.f76486c);
            this.f76484a = null;
            return cVar;
        }

        public b d(ut.a aVar) {
            if (this.f76484a == null) {
                throw new IllegalStateException("setAnnotations cannot be called after build()");
            }
            this.f76485b = aVar;
            return this;
        }

        public b e(int i11) {
            if (this.f76484a == null) {
                throw new IllegalStateException("setPrimaryKeyId cannot be called after build()");
            }
            this.f76486c = Integer.valueOf(i11);
            return this;
        }
    }

    /* JADX INFO: renamed from: ut.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MonitoringKeysetInfo.java */
    public static final class C1154c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final k f76487a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f76488b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f76489c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f76490d;

        public int a() {
            return this.f76488b;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C1154c)) {
                return false;
            }
            C1154c c1154c = (C1154c) obj;
            return this.f76487a == c1154c.f76487a && this.f76488b == c1154c.f76488b && this.f76489c.equals(c1154c.f76489c) && this.f76490d.equals(c1154c.f76490d);
        }

        public int hashCode() {
            return Objects.hash(this.f76487a, Integer.valueOf(this.f76488b), this.f76489c, this.f76490d);
        }

        public String toString() {
            return String.format("(status=%s, keyId=%s, keyType='%s', keyPrefix='%s')", this.f76487a, Integer.valueOf(this.f76488b), this.f76489c, this.f76490d);
        }

        private C1154c(k kVar, int i11, String str, String str2) {
            this.f76487a = kVar;
            this.f76488b = i11;
            this.f76489c = str;
            this.f76490d = str2;
        }
    }

    public static b a() {
        return new b();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f76481a.equals(cVar.f76481a) && this.f76482b.equals(cVar.f76482b) && Objects.equals(this.f76483c, cVar.f76483c);
    }

    public int hashCode() {
        return Objects.hash(this.f76481a, this.f76482b);
    }

    public String toString() {
        return String.format("(annotations=%s, entries=%s, primaryKeyId=%s)", this.f76481a, this.f76482b, this.f76483c);
    }

    private c(ut.a aVar, List<C1154c> list, Integer num) {
        this.f76481a = aVar;
        this.f76482b = list;
        this.f76483c = num;
    }
}
