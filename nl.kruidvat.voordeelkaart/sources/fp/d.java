package fp;

import java.io.Serializable;
import ro.a0;

/* JADX INFO: compiled from: FilteredBeanPropertyWriter.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d {

    /* JADX INFO: compiled from: FilteredBeanPropertyWriter.java */
    private static final class a extends ep.c implements Serializable {
        protected final ep.c A;
        protected final Class<?>[] B;

        protected a(ep.c cVar, Class<?>[] clsArr) {
            super(cVar);
            this.A = cVar;
            this.B = clsArr;
        }

        private final boolean D(Class<?> cls) {
            if (cls == null) {
                return true;
            }
            int length = this.B.length;
            for (int i11 = 0; i11 < length; i11++) {
                if (this.B[i11].isAssignableFrom(cls)) {
                    return true;
                }
            }
            return false;
        }

        @Override // ep.c
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public a t(ip.s sVar) {
            return new a(this.A.t(sVar), this.B);
        }

        @Override // ep.c
        public void j(ro.o<Object> oVar) {
            this.A.j(oVar);
        }

        @Override // ep.c
        public void k(ro.o<Object> oVar) {
            this.A.k(oVar);
        }

        @Override // ep.c
        public void u(Object obj, com.fasterxml.jackson.core.e eVar, a0 a0Var) throws Exception {
            if (D(a0Var.W())) {
                this.A.u(obj, eVar, a0Var);
            } else {
                this.A.y(obj, eVar, a0Var);
            }
        }

        @Override // ep.c
        public void v(Object obj, com.fasterxml.jackson.core.e eVar, a0 a0Var) throws Exception {
            if (D(a0Var.W())) {
                this.A.v(obj, eVar, a0Var);
            } else {
                this.A.x(obj, eVar, a0Var);
            }
        }
    }

    /* JADX INFO: compiled from: FilteredBeanPropertyWriter.java */
    private static final class b extends ep.c implements Serializable {
        protected final ep.c A;
        protected final Class<?> B;

        protected b(ep.c cVar, Class<?> cls) {
            super(cVar);
            this.A = cVar;
            this.B = cls;
        }

        @Override // ep.c
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public b t(ip.s sVar) {
            return new b(this.A.t(sVar), this.B);
        }

        @Override // ep.c
        public void j(ro.o<Object> oVar) {
            this.A.j(oVar);
        }

        @Override // ep.c
        public void k(ro.o<Object> oVar) {
            this.A.k(oVar);
        }

        @Override // ep.c
        public void u(Object obj, com.fasterxml.jackson.core.e eVar, a0 a0Var) throws Exception {
            Class<?> clsW = a0Var.W();
            if (clsW == null || this.B.isAssignableFrom(clsW)) {
                this.A.u(obj, eVar, a0Var);
            } else {
                this.A.y(obj, eVar, a0Var);
            }
        }

        @Override // ep.c
        public void v(Object obj, com.fasterxml.jackson.core.e eVar, a0 a0Var) throws Exception {
            Class<?> clsW = a0Var.W();
            if (clsW == null || this.B.isAssignableFrom(clsW)) {
                this.A.v(obj, eVar, a0Var);
            } else {
                this.A.x(obj, eVar, a0Var);
            }
        }
    }

    public static ep.c a(ep.c cVar, Class<?>[] clsArr) {
        return clsArr.length == 1 ? new b(cVar, clsArr[0]) : new a(cVar, clsArr);
    }
}
