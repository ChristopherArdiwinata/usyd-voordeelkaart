package yo;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: AnnotationCollector.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final ip.b f91039b = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Object f91040a;

    /* JADX INFO: compiled from: AnnotationCollector.java */
    static class a extends q {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f91041c = new a(null);

        a(Object obj) {
            super(obj);
        }

        @Override // yo.q
        public q a(Annotation annotation) {
            return new e(this.f91040a, annotation.annotationType(), annotation);
        }

        @Override // yo.q
        public r b() {
            return new r();
        }

        @Override // yo.q
        public ip.b c() {
            return q.f91039b;
        }

        @Override // yo.q
        public boolean f(Annotation annotation) {
            return false;
        }
    }

    /* JADX INFO: compiled from: AnnotationCollector.java */
    static class b extends q {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected final HashMap<Class<?>, Annotation> f91042c;

        public b(Object obj, Class<?> cls, Annotation annotation, Class<?> cls2, Annotation annotation2) {
            super(obj);
            HashMap<Class<?>, Annotation> map = new HashMap<>();
            this.f91042c = map;
            map.put(cls, annotation);
            map.put(cls2, annotation2);
        }

        @Override // yo.q
        public q a(Annotation annotation) {
            this.f91042c.put(annotation.annotationType(), annotation);
            return this;
        }

        @Override // yo.q
        public r b() {
            r rVar = new r();
            Iterator<Annotation> it = this.f91042c.values().iterator();
            while (it.hasNext()) {
                rVar.e(it.next());
            }
            return rVar;
        }

        @Override // yo.q
        public ip.b c() {
            if (this.f91042c.size() != 2) {
                return new r(this.f91042c);
            }
            Iterator<Map.Entry<Class<?>, Annotation>> it = this.f91042c.entrySet().iterator();
            Map.Entry<Class<?>, Annotation> next = it.next();
            Map.Entry<Class<?>, Annotation> next2 = it.next();
            return new f(next.getKey(), next.getValue(), next2.getKey(), next2.getValue());
        }

        @Override // yo.q
        public boolean f(Annotation annotation) {
            return this.f91042c.containsKey(annotation.annotationType());
        }
    }

    /* JADX INFO: compiled from: AnnotationCollector.java */
    public static class c implements ip.b, Serializable {
        c() {
        }

        @Override // ip.b
        public <A extends Annotation> A a(Class<A> cls) {
            return null;
        }

        @Override // ip.b
        public boolean b(Class<?> cls) {
            return false;
        }

        @Override // ip.b
        public boolean c(Class<? extends Annotation>[] clsArr) {
            return false;
        }

        @Override // ip.b
        public int size() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: AnnotationCollector.java */
    public static class d implements ip.b, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<?> f91043a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Annotation f91044b;

        public d(Class<?> cls, Annotation annotation) {
            this.f91043a = cls;
            this.f91044b = annotation;
        }

        @Override // ip.b
        public <A extends Annotation> A a(Class<A> cls) {
            if (this.f91043a == cls) {
                return (A) this.f91044b;
            }
            return null;
        }

        @Override // ip.b
        public boolean b(Class<?> cls) {
            return this.f91043a == cls;
        }

        @Override // ip.b
        public boolean c(Class<? extends Annotation>[] clsArr) {
            for (Class<? extends Annotation> cls : clsArr) {
                if (cls == this.f91043a) {
                    return true;
                }
            }
            return false;
        }

        @Override // ip.b
        public int size() {
            return 1;
        }
    }

    /* JADX INFO: compiled from: AnnotationCollector.java */
    static class e extends q {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Class<?> f91045c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Annotation f91046d;

        public e(Object obj, Class<?> cls, Annotation annotation) {
            super(obj);
            this.f91045c = cls;
            this.f91046d = annotation;
        }

        @Override // yo.q
        public q a(Annotation annotation) {
            Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
            Class<?> cls = this.f91045c;
            if (cls != clsAnnotationType) {
                return new b(this.f91040a, cls, this.f91046d, clsAnnotationType, annotation);
            }
            this.f91046d = annotation;
            return this;
        }

        @Override // yo.q
        public r b() {
            return r.g(this.f91045c, this.f91046d);
        }

        @Override // yo.q
        public ip.b c() {
            return new d(this.f91045c, this.f91046d);
        }

        @Override // yo.q
        public boolean f(Annotation annotation) {
            return annotation.annotationType() == this.f91045c;
        }
    }

    /* JADX INFO: compiled from: AnnotationCollector.java */
    public static class f implements ip.b, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<?> f91047a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class<?> f91048b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Annotation f91049c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Annotation f91050d;

        public f(Class<?> cls, Annotation annotation, Class<?> cls2, Annotation annotation2) {
            this.f91047a = cls;
            this.f91049c = annotation;
            this.f91048b = cls2;
            this.f91050d = annotation2;
        }

        @Override // ip.b
        public <A extends Annotation> A a(Class<A> cls) {
            if (this.f91047a == cls) {
                return (A) this.f91049c;
            }
            if (this.f91048b == cls) {
                return (A) this.f91050d;
            }
            return null;
        }

        @Override // ip.b
        public boolean b(Class<?> cls) {
            return this.f91047a == cls || this.f91048b == cls;
        }

        @Override // ip.b
        public boolean c(Class<? extends Annotation>[] clsArr) {
            for (Class<? extends Annotation> cls : clsArr) {
                if (cls == this.f91047a || cls == this.f91048b) {
                    return true;
                }
            }
            return false;
        }

        @Override // ip.b
        public int size() {
            return 2;
        }
    }

    protected q(Object obj) {
        this.f91040a = obj;
    }

    public static ip.b d() {
        return f91039b;
    }

    public static q e() {
        return a.f91041c;
    }

    public abstract q a(Annotation annotation);

    public abstract r b();

    public abstract ip.b c();

    public abstract boolean f(Annotation annotation);
}
