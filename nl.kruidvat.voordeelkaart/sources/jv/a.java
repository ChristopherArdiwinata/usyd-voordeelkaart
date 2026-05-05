package jv;

import java.lang.annotation.Annotation;
import jv.d;

/* JADX INFO: compiled from: AtProtobuf.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f42745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d.a f42746b = d.a.DEFAULT;

    /* JADX INFO: renamed from: jv.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AtProtobuf.java */
    private static final class C0602a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f42747a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d.a f42748b;

        C0602a(int i11, d.a aVar) {
            this.f42747a = i11;
            this.f42748b = aVar;
        }

        @Override // java.lang.annotation.Annotation
        public Class<? extends Annotation> annotationType() {
            return d.class;
        }

        @Override // java.lang.annotation.Annotation
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f42747a == dVar.tag() && this.f42748b.equals(dVar.intEncoding());
        }

        @Override // java.lang.annotation.Annotation
        public int hashCode() {
            return (14552422 ^ this.f42747a) + (this.f42748b.hashCode() ^ 2041407134);
        }

        @Override // jv.d
        public d.a intEncoding() {
            return this.f42748b;
        }

        @Override // jv.d
        public int tag() {
            return this.f42747a;
        }

        @Override // java.lang.annotation.Annotation
        public String toString() {
            return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f42747a + "intEncoding=" + this.f42748b + ')';
        }
    }

    public static a b() {
        return new a();
    }

    public d a() {
        return new C0602a(this.f42745a, this.f42746b);
    }

    public a c(int i11) {
        this.f42745a = i11;
        return this;
    }
}
