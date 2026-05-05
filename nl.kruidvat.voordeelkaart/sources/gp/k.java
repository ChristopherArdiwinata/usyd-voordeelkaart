package gp;

import java.io.IOException;
import java.text.DateFormat;
import java.util.Date;

/* JADX INFO: compiled from: DateSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
@so.b
public class k extends l<Date> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k f32860f = new k();

    public k() {
        this(null, null);
    }

    @Override // gp.j0, ro.o
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void f(Date date, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
        if (v(a0Var)) {
            eVar.Z1(z(date));
        } else {
            x(date, eVar, a0Var);
        }
    }

    @Override // gp.l
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public k y(Boolean bool, DateFormat dateFormat) {
        return new k(bool, dateFormat);
    }

    protected long z(Date date) {
        if (date == null) {
            return 0L;
        }
        return date.getTime();
    }

    public k(Boolean bool, DateFormat dateFormat) {
        super(Date.class, bool, dateFormat);
    }
}
