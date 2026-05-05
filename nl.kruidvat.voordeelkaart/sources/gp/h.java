package gp;

import java.io.IOException;
import java.text.DateFormat;
import java.util.Calendar;

/* JADX INFO: compiled from: CalendarSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
@so.b
public class h extends l<Calendar> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final h f32851f = new h();

    public h() {
        this(null, null);
    }

    @Override // gp.j0, ro.o
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void f(Calendar calendar, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
        if (v(a0Var)) {
            eVar.Z1(z(calendar));
        } else {
            x(calendar.getTime(), eVar, a0Var);
        }
    }

    @Override // gp.l
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public h y(Boolean bool, DateFormat dateFormat) {
        return new h(bool, dateFormat);
    }

    protected long z(Calendar calendar) {
        if (calendar == null) {
            return 0L;
        }
        return calendar.getTimeInMillis();
    }

    public h(Boolean bool, DateFormat dateFormat) {
        super(Calendar.class, bool, dateFormat);
    }
}
