package kotlin;

import a40.a;
import com.adyen.threeds2.R;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import n4.m;

/* JADX INFO: renamed from: z3.r4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SlotTable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00010\u0002B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\rH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b\u001c\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\u0016¨\u0006\u001f"}, d2 = {"Lz3/r4;", "Ln4/m;", "", "Lz3/q4;", "table", "", "group", "version", "<init>", "(Lz3/q4;II)V", "Ll30/j0;", "b", "()V", "", "iterator", "()Ljava/util/Iterator;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "Lz3/q4;", "getTable", "()Lz3/q4;", "I", "getGroup", "c", "getVersion", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C3913r4 implements m, Iterable<m>, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C3906q4 table;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int group;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int version;

    public C3913r4(C3906q4 c3906q4, int i11, int i12) {
        this.table = c3906q4;
        this.group = i11;
        this.version = i12;
    }

    private final void b() {
        if (this.table.getVersion() != this.version) {
            C3920s4.u();
        }
    }

    public boolean equals(Object other) {
        if (!(other instanceof C3913r4)) {
            return false;
        }
        C3913r4 c3913r4 = (C3913r4) other;
        return c3913r4.group == this.group && c3913r4.version == this.version && s.e(c3913r4.table, this.table);
    }

    public int hashCode() {
        return this.group + (this.table.hashCode() * 31);
    }

    @Override // java.lang.Iterable
    public Iterator<m> iterator() {
        b();
        C3875m1 c3875m1F = this.table.F(this.group);
        if (c3875m1F != null) {
            C3906q4 c3906q4 = this.table;
            int i11 = this.group;
            return new C3900p5(c3906q4, i11, c3875m1F, new C3803c(i11));
        }
        C3906q4 c3906q42 = this.table;
        int i12 = this.group;
        return new C3861k1(c3906q42, i12 + 1, i12 + C3920s4.o(c3906q42.getGroups(), this.group));
    }
}
