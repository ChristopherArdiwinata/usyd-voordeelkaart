package ub;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: ub.a, reason: from toString */
/* JADX INFO: compiled from: CashAppLogEntry.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lub/a;", "", "", "level", "", "tag", "msg", "", "throwable", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getLevel", "b", "Ljava/lang/String;", "getTag", "c", "getMsg", "d", "Ljava/lang/Throwable;", "getThrowable", "()Ljava/lang/Throwable;", "logging_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CashAppLogEntry {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final int level;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String tag;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String msg;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final Throwable throwable;

    public CashAppLogEntry(int i11, String tag, String msg, Throwable th2) {
        s.i(tag, "tag");
        s.i(msg, "msg");
        this.level = i11;
        this.tag = tag;
        this.msg = msg;
        this.throwable = th2;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CashAppLogEntry)) {
            return false;
        }
        CashAppLogEntry cashAppLogEntry = (CashAppLogEntry) other;
        return this.level == cashAppLogEntry.level && s.e(this.tag, cashAppLogEntry.tag) && s.e(this.msg, cashAppLogEntry.msg) && s.e(this.throwable, cashAppLogEntry.throwable);
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.level) * 31) + this.tag.hashCode()) * 31) + this.msg.hashCode()) * 31;
        Throwable th2 = this.throwable;
        return iHashCode + (th2 == null ? 0 : th2.hashCode());
    }

    public String toString() {
        return "CashAppLogEntry(level=" + this.level + ", tag=" + this.tag + ", msg=" + this.msg + ", throwable=" + this.throwable + ")";
    }

    public /* synthetic */ CashAppLogEntry(int i11, String str, String str2, Throwable th2, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, str, str2, (i12 & 8) != 0 ? null : th2);
    }
}
