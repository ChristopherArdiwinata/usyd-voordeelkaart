package es;

import android.animation.TypeEvaluator;
import android.graphics.drawable.Drawable;
import android.util.Property;
import androidx.annotation.NonNull;
import es.c;

/* JADX INFO: compiled from: CircularRevealWidget.java */
/* JADX INFO: loaded from: classes4.dex */
public interface d extends c.a {

    /* JADX INFO: compiled from: CircularRevealWidget.java */
    public static class b implements TypeEvaluator<e> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final TypeEvaluator<e> f26714b = new b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f26715a = new e();

        @Override // android.animation.TypeEvaluator
        @NonNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e evaluate(float f11, @NonNull e eVar, @NonNull e eVar2) {
            this.f26715a.b(ks.a.e(eVar.f26718a, eVar2.f26718a, f11), ks.a.e(eVar.f26719b, eVar2.f26719b, f11), ks.a.e(eVar.f26720c, eVar2.f26720c, f11));
            return this.f26715a;
        }
    }

    /* JADX INFO: compiled from: CircularRevealWidget.java */
    public static class c extends Property<d, e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Property<d, e> f26716a = new c("circularReveal");

        private c(String str) {
            super(e.class, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e get(@NonNull d dVar) {
            return dVar.getRevealInfo();
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(@NonNull d dVar, e eVar) {
            dVar.setRevealInfo(eVar);
        }
    }

    /* JADX INFO: renamed from: es.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CircularRevealWidget.java */
    public static class C0382d extends Property<d, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Property<d, Integer> f26717a = new C0382d("circularRevealScrimColor");

        private C0382d(String str) {
            super(Integer.class, str);
        }

        @Override // android.util.Property
        @NonNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer get(@NonNull d dVar) {
            return Integer.valueOf(dVar.getCircularRevealScrimColor());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(@NonNull d dVar, @NonNull Integer num) {
            dVar.setCircularRevealScrimColor(num.intValue());
        }
    }

    /* JADX INFO: compiled from: CircularRevealWidget.java */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f26718a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f26719b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f26720c;

        public boolean a() {
            return this.f26720c == Float.MAX_VALUE;
        }

        public void b(float f11, float f12, float f13) {
            this.f26718a = f11;
            this.f26719b = f12;
            this.f26720c = f13;
        }

        public void c(@NonNull e eVar) {
            b(eVar.f26718a, eVar.f26719b, eVar.f26720c);
        }

        private e() {
        }

        public e(float f11, float f12, float f13) {
            this.f26718a = f11;
            this.f26719b = f12;
            this.f26720c = f13;
        }

        public e(@NonNull e eVar) {
            this(eVar.f26718a, eVar.f26719b, eVar.f26720c);
        }
    }

    void a();

    void b();

    int getCircularRevealScrimColor();

    e getRevealInfo();

    void setCircularRevealOverlayDrawable(Drawable drawable);

    void setCircularRevealScrimColor(int i11);

    void setRevealInfo(e eVar);
}
