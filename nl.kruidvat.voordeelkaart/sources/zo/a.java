package zo;

import io.h;
import ip.h;
import ip.u;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import to.q;
import yo.d;
import yo.f;

/* JADX INFO: compiled from: JDK14Util.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: zo.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: JDK14Util.java */
    static class C1362a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final d f93552a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final q<?> f93553b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected final ro.b f93554c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected final List<f> f93555d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected final f f93556e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected final b[] f93557f;

        C1362a(d dVar, ro.b bVar, q<?> qVar) {
            this.f93552a = dVar;
            this.f93554c = bVar;
            this.f93553b = qVar;
            b[] bVarArrB = c.c().b(dVar.e());
            this.f93557f = bVarArrB;
            f fVarQ = null;
            if (bVarArrB == null) {
                this.f93555d = dVar.p();
                this.f93556e = null;
                return;
            }
            int length = bVarArrB.length;
            if (length != 0) {
                List<f> listP = dVar.p();
                this.f93555d = listP;
                Iterator<f> it = listP.iterator();
                loop0: while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    f next = it.next();
                    if (next.v() == length) {
                        for (int i11 = 0; i11 < length; i11++) {
                            if (!next.y(i11).equals(this.f93557f[i11].f93558a)) {
                                break;
                            }
                        }
                        fVarQ = next;
                        break loop0;
                    }
                }
            } else {
                fVarQ = dVar.q();
                this.f93555d = Collections.singletonList(fVarQ);
            }
            if (fVarQ != null) {
                this.f93556e = fVarQ;
                return;
            }
            throw new IllegalArgumentException("Failed to find the canonical Record constructor of type " + h.G(this.f93552a.f()));
        }

        public f a(List<String> list) {
            for (f fVar : this.f93555d) {
                h.a aVarH = this.f93554c.h(this.f93553b, fVar);
                if (aVarH != null && h.a.DISABLED != aVarH && (h.a.DELEGATING == aVarH || fVar != this.f93556e)) {
                    return null;
                }
            }
            b[] bVarArr = this.f93557f;
            if (bVarArr == null) {
                return null;
            }
            for (b bVar : bVarArr) {
                list.add(bVar.f93559b);
            }
            return this.f93556e;
        }
    }

    /* JADX INFO: compiled from: JDK14Util.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<?> f93558a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f93559b;

        public b(Class<?> cls, String str) {
            this.f93558a = cls;
            this.f93559b = str;
        }
    }

    /* JADX INFO: compiled from: JDK14Util.java */
    static class c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final c f93560d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final RuntimeException f93561e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f93562a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Method f93563b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Method f93564c;

        static {
            c cVar = null;
            try {
                e = null;
                cVar = new c();
            } catch (RuntimeException e11) {
                e = e11;
            }
            f93560d = cVar;
            f93561e = e;
        }

        private c() throws RuntimeException {
            try {
                this.f93562a = Class.class.getMethod("getRecordComponents", null);
                Class<?> cls = Class.forName("java.lang.reflect.RecordComponent");
                this.f93563b = cls.getMethod("getName", null);
                this.f93564c = cls.getMethod("getType", null);
            } catch (Exception e11) {
                throw new RuntimeException(String.format("Failed to access Methods needed to support `java.lang.Record`: (%s) %s", e11.getClass().getName(), e11.getMessage()), e11);
            }
        }

        public static c c() {
            RuntimeException runtimeException = f93561e;
            if (runtimeException == null) {
                return f93560d;
            }
            throw runtimeException;
        }

        public String[] a(Class<?> cls) throws IllegalArgumentException {
            Object[] objArrD = d(cls);
            if (objArrD == null) {
                return null;
            }
            String[] strArr = new String[objArrD.length];
            for (int i11 = 0; i11 < objArrD.length; i11++) {
                try {
                    strArr[i11] = (String) this.f93563b.invoke(objArrD[i11], null);
                } catch (Exception e11) {
                    throw new IllegalArgumentException(String.format("Failed to access name of field #%d (of %d) of Record type %s", Integer.valueOf(i11), Integer.valueOf(objArrD.length), ip.h.Y(cls)), e11);
                }
            }
            return strArr;
        }

        public b[] b(Class<?> cls) throws IllegalArgumentException {
            Object[] objArrD = d(cls);
            if (objArrD == null) {
                return null;
            }
            b[] bVarArr = new b[objArrD.length];
            for (int i11 = 0; i11 < objArrD.length; i11++) {
                try {
                    try {
                        bVarArr[i11] = new b((Class) this.f93564c.invoke(objArrD[i11], null), (String) this.f93563b.invoke(objArrD[i11], null));
                    } catch (Exception e11) {
                        throw new IllegalArgumentException(String.format("Failed to access type of field #%d (of %d) of Record type %s", Integer.valueOf(i11), Integer.valueOf(objArrD.length), ip.h.Y(cls)), e11);
                    }
                } catch (Exception e12) {
                    throw new IllegalArgumentException(String.format("Failed to access name of field #%d (of %d) of Record type %s", Integer.valueOf(i11), Integer.valueOf(objArrD.length), ip.h.Y(cls)), e12);
                }
            }
            return bVarArr;
        }

        protected Object[] d(Class<?> cls) throws IllegalArgumentException {
            try {
                return (Object[]) this.f93562a.invoke(cls, null);
            } catch (Exception e11) {
                if (u.b(e11)) {
                    return null;
                }
                throw new IllegalArgumentException("Failed to access RecordComponents of type " + ip.h.Y(cls));
            }
        }
    }

    public static f a(d dVar, ro.b bVar, q<?> qVar, List<String> list) {
        return new C1362a(dVar, bVar, qVar).a(list);
    }

    public static String[] b(Class<?> cls) {
        return c.c().a(cls);
    }
}
