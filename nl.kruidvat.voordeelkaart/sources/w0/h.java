package w0;

import android.hardware.camera2.params.InputConfiguration;
import android.os.Build;
import java.util.Objects;

/* JADX INFO: compiled from: InputConfigurationCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f82141a;

    /* JADX INFO: compiled from: InputConfigurationCompat.java */
    private static class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InputConfiguration f82142a;

        a(Object obj) {
            this.f82142a = (InputConfiguration) obj;
        }

        @Override // w0.h.c
        public Object a() {
            return this.f82142a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof c) {
                return Objects.equals(this.f82142a, ((c) obj).a());
            }
            return false;
        }

        public int hashCode() {
            return this.f82142a.hashCode();
        }

        public String toString() {
            return this.f82142a.toString();
        }
    }

    /* JADX INFO: compiled from: InputConfigurationCompat.java */
    private static final class b extends a {
        b(Object obj) {
            super(obj);
        }
    }

    /* JADX INFO: compiled from: InputConfigurationCompat.java */
    private interface c {
        Object a();
    }

    private h(c cVar) {
        this.f82141a = cVar;
    }

    public static h b(Object obj) {
        if (obj == null) {
            return null;
        }
        return Build.VERSION.SDK_INT >= 31 ? new h(new b(obj)) : new h(new a(obj));
    }

    public Object a() {
        return this.f82141a.a();
    }

    public boolean equals(Object obj) {
        if (obj instanceof h) {
            return this.f82141a.equals(((h) obj).f82141a);
        }
        return false;
    }

    public int hashCode() {
        return this.f82141a.hashCode();
    }

    public String toString() {
        return this.f82141a.toString();
    }
}
