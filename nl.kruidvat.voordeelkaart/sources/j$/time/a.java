package j$.time;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends b implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f40521b;
    private static final long serialVersionUID = 6740630888130243051L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ZoneId f40522a;

    public a(ZoneId zoneId) {
        this.f40522a = zoneId;
    }

    static {
        System.currentTimeMillis();
        f40521b = new a(ZoneOffset.UTC);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.f40522a.equals(((a) obj).f40522a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f40522a.hashCode() + 1;
    }

    public final String toString() {
        return "SystemClock[" + this.f40522a + "]";
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
    }
}
