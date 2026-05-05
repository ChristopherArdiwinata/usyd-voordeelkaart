package wo;

import com.fasterxml.jackson.databind.JsonMappingException;
import io.k;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashSet;
import java.util.TimeZone;

/* JADX INFO: compiled from: DateDeserializers.java */
/* JADX INFO: loaded from: classes4.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final HashSet<String> f84434a;

    /* JADX INFO: compiled from: DateDeserializers.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f84435a;

        static {
            int[] iArr = new int[to.b.values().length];
            f84435a = iArr;
            try {
                iArr[to.b.AsEmpty.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f84435a[to.b.AsNull.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f84435a[to.b.TryConvert.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: DateDeserializers.java */
    @so.b
    public static class d extends c<Date> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final d f84439g = new d();

        public d() {
            super(Date.class);
        }

        @Override // ro.l
        /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
        public Date e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
            return h0(gVar, gVar2);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // wo.k.c
        /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
        public d T0(DateFormat dateFormat, String str) {
            return new d(this, dateFormat, str);
        }

        @Override // wo.k.c, uo.i
        public /* bridge */ /* synthetic */ ro.l a(ro.g gVar, ro.d dVar) throws JsonMappingException {
            return super.a(gVar, dVar);
        }

        @Override // ro.l
        public Object k(ro.g gVar) {
            return new Date(0L);
        }

        @Override // wo.k.c, wo.g0, ro.l
        public /* bridge */ /* synthetic */ hp.g q() {
            return super.q();
        }

        public d(d dVar, DateFormat dateFormat, String str) {
            super(dVar, dateFormat, str);
        }
    }

    static {
        HashSet<String> hashSet = new HashSet<>();
        f84434a = hashSet;
        hashSet.add("java.util.Calendar");
        hashSet.add("java.util.GregorianCalendar");
        hashSet.add("java.util.Date");
    }

    public static ro.l<?> a(Class<?> cls, String str) {
        if (!f84434a.contains(str)) {
            return null;
        }
        if (cls == Calendar.class) {
            return new b();
        }
        if (cls == Date.class) {
            return d.f84439g;
        }
        if (cls == GregorianCalendar.class) {
            return new b(GregorianCalendar.class);
        }
        return null;
    }

    /* JADX INFO: compiled from: DateDeserializers.java */
    @so.b
    public static class b extends c<Calendar> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        protected final Constructor<Calendar> f84436g;

        public b() {
            super(Calendar.class);
            this.f84436g = null;
        }

        @Override // ro.l
        /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
        public Calendar e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
            Date dateH0 = h0(gVar, gVar2);
            if (dateH0 == null) {
                return null;
            }
            Constructor<Calendar> constructor = this.f84436g;
            if (constructor == null) {
                return gVar2.A(dateH0);
            }
            try {
                Calendar calendarNewInstance = constructor.newInstance(null);
                calendarNewInstance.setTimeInMillis(dateH0.getTime());
                TimeZone timeZoneZ = gVar2.Z();
                if (timeZoneZ == null) {
                    return calendarNewInstance;
                }
                calendarNewInstance.setTimeZone(timeZoneZ);
                return calendarNewInstance;
            } catch (Exception e11) {
                return (Calendar) gVar2.b0(o(), dateH0, e11);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // wo.k.c
        /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
        public b T0(DateFormat dateFormat, String str) {
            return new b(this, dateFormat, str);
        }

        @Override // wo.k.c, uo.i
        public /* bridge */ /* synthetic */ ro.l a(ro.g gVar, ro.d dVar) throws JsonMappingException {
            return super.a(gVar, dVar);
        }

        @Override // ro.l
        public Object k(ro.g gVar) {
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            gregorianCalendar.setTimeInMillis(0L);
            return gregorianCalendar;
        }

        @Override // wo.k.c, wo.g0, ro.l
        public /* bridge */ /* synthetic */ hp.g q() {
            return super.q();
        }

        public b(Class<? extends Calendar> cls) {
            super(cls);
            this.f84436g = ip.h.q(cls, false);
        }

        public b(b bVar, DateFormat dateFormat, String str) {
            super(bVar, dateFormat, str);
            this.f84436g = bVar.f84436g;
        }
    }

    /* JADX INFO: compiled from: DateDeserializers.java */
    protected static abstract class c<T> extends g0<T> implements uo.i {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected final DateFormat f84437e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected final String f84438f;

        protected c(Class<?> cls) {
            super(cls);
            this.f84437e = null;
            this.f84438f = null;
        }

        protected abstract c<T> T0(DateFormat dateFormat, String str);

        public ro.l<?> a(ro.g gVar, ro.d dVar) throws JsonMappingException {
            DateFormat dateFormat;
            DateFormat dateFormatX;
            k.d dVarJ0 = J0(gVar, dVar, o());
            if (dVarJ0 != null) {
                TimeZone timeZoneJ = dVarJ0.j();
                Boolean boolF = dVarJ0.f();
                if (dVarJ0.m()) {
                    String strH = dVarJ0.h();
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat(strH, dVarJ0.l() ? dVarJ0.g() : gVar.W());
                    if (timeZoneJ == null) {
                        timeZoneJ = gVar.Z();
                    }
                    simpleDateFormat.setTimeZone(timeZoneJ);
                    if (boolF != null) {
                        simpleDateFormat.setLenient(boolF.booleanValue());
                    }
                    return T0(simpleDateFormat, strH);
                }
                if (timeZoneJ != null) {
                    DateFormat dateFormatK = gVar.k().k();
                    if (dateFormatK.getClass() == ip.a0.class) {
                        ip.a0 a0VarY = ((ip.a0) dateFormatK).z(timeZoneJ).y(dVarJ0.l() ? dVarJ0.g() : gVar.W());
                        dateFormatX = a0VarY;
                        if (boolF != null) {
                            dateFormatX = a0VarY.x(boolF);
                        }
                    } else {
                        DateFormat dateFormat2 = (DateFormat) dateFormatK.clone();
                        dateFormat2.setTimeZone(timeZoneJ);
                        dateFormatX = dateFormat2;
                        if (boolF != null) {
                            dateFormat2.setLenient(boolF.booleanValue());
                            dateFormatX = dateFormat2;
                        }
                    }
                    return T0(dateFormatX, this.f84438f);
                }
                if (boolF != null) {
                    DateFormat dateFormatK2 = gVar.k().k();
                    String strV = this.f84438f;
                    if (dateFormatK2.getClass() == ip.a0.class) {
                        ip.a0 a0VarX = ((ip.a0) dateFormatK2).x(boolF);
                        strV = a0VarX.v();
                        dateFormat = a0VarX;
                    } else {
                        DateFormat dateFormat3 = (DateFormat) dateFormatK2.clone();
                        dateFormat3.setLenient(boolF.booleanValue());
                        boolean z11 = dateFormat3 instanceof SimpleDateFormat;
                        dateFormat = dateFormat3;
                        if (z11) {
                            ((SimpleDateFormat) dateFormat3).toPattern();
                            dateFormat = dateFormat3;
                        }
                    }
                    if (strV == null) {
                        strV = "[unknown]";
                    }
                    return T0(dateFormat, strV);
                }
            }
            return this;
        }

        @Override // wo.c0
        protected Date h0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
            Date date;
            if (this.f84437e == null || !gVar.f2(com.fasterxml.jackson.core.i.VALUE_STRING)) {
                return super.h0(gVar, gVar2);
            }
            String strTrim = gVar.R1().trim();
            if (strTrim.isEmpty()) {
                if (a.f84435a[B(gVar2, strTrim).ordinal()] != 1) {
                    return null;
                }
                return new Date(0L);
            }
            synchronized (this.f84437e) {
                try {
                    try {
                        date = this.f84437e.parse(strTrim);
                    } catch (ParseException unused) {
                        return (Date) gVar2.p0(o(), strTrim, "expected format \"%s\"", this.f84438f);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return date;
        }

        @Override // wo.g0, ro.l
        public hp.g q() {
            return hp.g.DateTime;
        }

        protected c(c<T> cVar, DateFormat dateFormat, String str) {
            super(cVar.f84370a);
            this.f84437e = dateFormat;
            this.f84438f = str;
        }
    }
}
