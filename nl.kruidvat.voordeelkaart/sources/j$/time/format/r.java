package j$.time.format;

import java.util.Calendar;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final char f40667g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f40668h;

    @Override // j$.time.format.i, j$.time.format.e
    public final int D(u uVar, CharSequence charSequence, int i11) {
        return f(uVar.f40678a.f40590b).D(uVar, charSequence, i11);
    }

    @Override // j$.time.format.i, j$.time.format.e
    public final boolean y(x xVar, StringBuilder sb2) {
        return f(xVar.f40688b.f40590b).y(xVar, sb2);
    }

    public r(char c11, int i11, int i12, int i13, int i14) {
        super(null, i12, i13, d0.NOT_NEGATIVE, i14);
        this.f40667g = c11;
        this.f40668h = i11;
    }

    @Override // j$.time.format.i
    public final i d() {
        if (this.f40640e == -1) {
            return this;
        }
        return new r(this.f40667g, this.f40668h, this.f40637b, this.f40638c, -1);
    }

    @Override // j$.time.format.i
    public final i e(int i11) {
        return new r(this.f40667g, this.f40668h, this.f40637b, this.f40638c, this.f40640e + i11);
    }

    public final i f(Locale locale) {
        j$.time.temporal.s sVar;
        ConcurrentMap concurrentMap = j$.time.temporal.t.f40764g;
        Objects.requireNonNull(locale, "locale");
        j$.time.temporal.t tVarA = j$.time.temporal.t.a(j$.time.d.f40582a[((((int) (((long) (r7.getFirstDayOfWeek() - 1)) % 7)) + 7) + j$.time.d.SUNDAY.ordinal()) % 7], Calendar.getInstance(new Locale(locale.getLanguage(), locale.getCountry())).getMinimalDaysInFirstWeek());
        char c11 = this.f40667g;
        if (c11 == 'W') {
            sVar = tVarA.f40769d;
        } else {
            if (c11 == 'Y') {
                j$.time.temporal.s sVar2 = tVarA.f40771f;
                int i11 = this.f40668h;
                if (i11 == 2) {
                    return new o(sVar2, 2, 2, o.f40660h, this.f40640e);
                }
                return new i(sVar2, i11, 19, i11 < 4 ? d0.NORMAL : d0.EXCEEDS_PAD, this.f40640e);
            }
            if (c11 == 'c' || c11 == 'e') {
                sVar = tVarA.f40768c;
            } else {
                if (c11 != 'w') {
                    throw new IllegalStateException("unreachable");
                }
                sVar = tVarA.f40770e;
            }
        }
        return new i(sVar, this.f40637b, this.f40638c, d0.NOT_NEGATIVE, this.f40640e);
    }

    @Override // j$.time.format.i
    public final String toString() {
        StringBuilder sb2 = new StringBuilder(30);
        sb2.append("Localized(");
        int i11 = this.f40668h;
        char c11 = this.f40667g;
        if (c11 != 'Y') {
            if (c11 == 'W') {
                sb2.append("WeekOfMonth");
            } else if (c11 == 'c' || c11 == 'e') {
                sb2.append("DayOfWeek");
            } else if (c11 == 'w') {
                sb2.append("WeekOfWeekBasedYear");
            }
            sb2.append(",");
            sb2.append(i11);
        } else if (i11 == 1) {
            sb2.append("WeekBasedYear");
        } else if (i11 == 2) {
            sb2.append("ReducedValue(WeekBasedYear,2,2,2000-01-01)");
        } else {
            sb2.append("WeekBasedYear,");
            sb2.append(i11);
            sb2.append(",19,");
            sb2.append(i11 < 4 ? d0.NORMAL : d0.EXCEEDS_PAD);
        }
        sb2.append(")");
        return sb2.toString();
    }
}
