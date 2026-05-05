package gp;

import com.fasterxml.jackson.databind.JsonMappingException;
import io.k;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: DateTimeSerializerBase.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class l<T> extends i0<T> implements ep.i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final Boolean f32861c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final DateFormat f32862d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final AtomicReference<DateFormat> f32863e;

    protected l(Class<T> cls, Boolean bool, DateFormat dateFormat) {
        super(cls);
        this.f32861c = bool;
        this.f32862d = dateFormat;
        this.f32863e = dateFormat == null ? null : new AtomicReference<>();
    }

    @Override // ep.i
    public ro.o<?> a(ro.a0 a0Var, ro.d dVar) throws JsonMappingException {
        k.d dVarP = p(a0Var, dVar, c());
        if (dVarP != null) {
            k.c cVarI = dVarP.i();
            if (cVarI.a()) {
                return y(Boolean.TRUE, null);
            }
            if (dVarP.m()) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(dVarP.h(), dVarP.l() ? dVarP.g() : a0Var.f0());
                simpleDateFormat.setTimeZone(dVarP.o() ? dVarP.j() : a0Var.g0());
                return y(Boolean.FALSE, simpleDateFormat);
            }
            boolean zL = dVarP.l();
            boolean zO = dVarP.o();
            boolean z11 = cVarI == k.c.STRING;
            if (zL || zO || z11) {
                DateFormat dateFormatK = a0Var.k().k();
                if (dateFormatK instanceof ip.a0) {
                    ip.a0 a0VarZ = (ip.a0) dateFormatK;
                    if (dVarP.l()) {
                        a0VarZ = a0VarZ.y(dVarP.g());
                    }
                    if (dVarP.o()) {
                        a0VarZ = a0VarZ.z(dVarP.j());
                    }
                    return y(Boolean.FALSE, a0VarZ);
                }
                if (!(dateFormatK instanceof SimpleDateFormat)) {
                    a0Var.p(c(), String.format("Configured `DateFormat` (%s) not a `SimpleDateFormat`; cannot configure `Locale` or `TimeZone`", dateFormatK.getClass().getName()));
                }
                SimpleDateFormat simpleDateFormat2 = (SimpleDateFormat) dateFormatK;
                SimpleDateFormat simpleDateFormat3 = zL ? new SimpleDateFormat(simpleDateFormat2.toPattern(), dVarP.g()) : (SimpleDateFormat) simpleDateFormat2.clone();
                TimeZone timeZoneJ = dVarP.j();
                if (timeZoneJ != null && !timeZoneJ.equals(simpleDateFormat3.getTimeZone())) {
                    simpleDateFormat3.setTimeZone(timeZoneJ);
                }
                return y(Boolean.FALSE, simpleDateFormat3);
            }
        }
        return this;
    }

    @Override // ro.o
    public boolean d(ro.a0 a0Var, T t11) {
        return false;
    }

    protected boolean v(ro.a0 a0Var) {
        Boolean bool = this.f32861c;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (this.f32862d != null) {
            return false;
        }
        if (a0Var != null) {
            return a0Var.n0(ro.z.WRITE_DATES_AS_TIMESTAMPS);
        }
        throw new IllegalArgumentException("Null SerializerProvider passed for " + c().getName());
    }

    protected void x(Date date, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
        if (this.f32862d == null) {
            a0Var.E(date, eVar);
            return;
        }
        DateFormat andSet = this.f32863e.getAndSet(null);
        if (andSet == null) {
            andSet = (DateFormat) this.f32862d.clone();
        }
        eVar.v2(andSet.format(date));
        androidx.camera.view.i.a(this.f32863e, null, andSet);
    }

    public abstract l<T> y(Boolean bool, DateFormat dateFormat);
}
