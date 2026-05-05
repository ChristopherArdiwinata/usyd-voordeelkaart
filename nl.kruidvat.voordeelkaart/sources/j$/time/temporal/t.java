package j$.time.temporal;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes2.dex */
public final class t implements Serializable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ConcurrentMap f40764g = new ConcurrentHashMap(4, 0.75f, 2);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final h f40765h;
    private static final long serialVersionUID = -1177360819670808121L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j$.time.d f40766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f40767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient s f40768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient s f40769d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient s f40770e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient s f40771f;

    static {
        new t(j$.time.d.MONDAY, 4);
        a(j$.time.d.SUNDAY, 1);
        f40765h = i.f40736d;
    }

    public static t a(j$.time.d dVar, int i11) {
        String str = dVar.toString() + i11;
        ConcurrentMap concurrentMap = f40764g;
        t tVar = (t) concurrentMap.get(str);
        if (tVar != null) {
            return tVar;
        }
        concurrentMap.putIfAbsent(str, new t(dVar, i11));
        return (t) concurrentMap.get(str);
    }

    public t(j$.time.d dVar, int i11) {
        ChronoUnit chronoUnit = ChronoUnit.DAYS;
        ChronoUnit chronoUnit2 = ChronoUnit.WEEKS;
        this.f40768c = new s("DayOfWeek", this, chronoUnit, chronoUnit2, s.f40755f);
        this.f40769d = new s("WeekOfMonth", this, chronoUnit2, ChronoUnit.MONTHS, s.f40756g);
        h hVar = i.f40736d;
        this.f40770e = new s("WeekOfWeekBasedYear", this, chronoUnit2, hVar, s.f40758i);
        this.f40771f = new s("WeekBasedYear", this, hVar, ChronoUnit.FOREVER, a.YEAR.f40727b);
        Objects.requireNonNull(dVar, "firstDayOfWeek");
        if (i11 < 1 || i11 > 7) {
            throw new IllegalArgumentException("Minimal number of days is invalid");
        }
        this.f40766a = dVar;
        this.f40767b = i11;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        if (this.f40766a == null) {
            throw new InvalidObjectException("firstDayOfWeek is null");
        }
        int i11 = this.f40767b;
        if (i11 < 1 || i11 > 7) {
            throw new InvalidObjectException("Minimal number of days is invalid");
        }
    }

    private Object readResolve() throws InvalidObjectException {
        try {
            return a(this.f40766a, this.f40767b);
        } catch (IllegalArgumentException e11) {
            throw new InvalidObjectException("Invalid serialized WeekFields: " + e11.getMessage());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t) && hashCode() == obj.hashCode();
    }

    public final int hashCode() {
        return (this.f40766a.ordinal() * 7) + this.f40767b;
    }

    public final String toString() {
        return "WeekFields[" + this.f40766a + "," + this.f40767b + "]";
    }
}
