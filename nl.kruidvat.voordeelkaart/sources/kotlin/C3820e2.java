package kotlin;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import l30.s;

/* JADX INFO: renamed from: z3.e2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Composer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0007\u0018\u00002\u00020\u0001Bo\b\u0000\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u001a\u0010\u000e\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f0\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000b¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u001c\u001a\u0004\b\u0018\u0010\u001dR\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\n\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u0014\u0010$R6\u0010\u000e\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f0\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b\u001e\u0010'\"\u0004\b(\u0010)R\u001a\u0010\u0010\u001a\u00020\u000f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010*\u001a\u0004\b\"\u0010+R\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010&\u001a\u0004\b%\u0010'¨\u0006,"}, d2 = {"Lz3/e2;", "", "Lz3/b2;", "content", "parameter", "Lz3/w0;", "composition", "Lz3/q4;", "slotTable", "Lz3/b;", "anchor", "", "Ll30/s;", "Lz3/p3;", "invalidations", "Lz3/e3;", "locals", "nestedReferences", "<init>", "(Lz3/b2;Ljava/lang/Object;Lz3/w0;Lz3/q4;Lz3/b;Ljava/util/List;Lz3/e3;Ljava/util/List;)V", "a", "Lz3/b2;", "c", "()Lz3/b2;", "b", "Ljava/lang/Object;", "g", "()Ljava/lang/Object;", "Lz3/w0;", "()Lz3/w0;", "d", "Lz3/q4;", "h", "()Lz3/q4;", "e", "Lz3/b;", "()Lz3/b;", "f", "Ljava/util/List;", "()Ljava/util/List;", "i", "(Ljava/util/List;)V", "Lz3/e3;", "()Lz3/e3;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3820e2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C3799b2<Object> content;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Object parameter;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3944w0 composition;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final C3906q4 slotTable;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final C3796b anchor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private List<? extends s<C3898p3, ? extends Object>> invalidations;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3821e3 locals;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final List<C3820e2> nestedReferences;

    public C3820e2(C3799b2<Object> c3799b2, Object obj, InterfaceC3944w0 interfaceC3944w0, C3906q4 c3906q4, C3796b c3796b, List<? extends s<C3898p3, ? extends Object>> list, InterfaceC3821e3 interfaceC3821e3, List<C3820e2> list2) {
        this.content = c3799b2;
        this.parameter = obj;
        this.composition = interfaceC3944w0;
        this.slotTable = c3906q4;
        this.anchor = c3796b;
        this.invalidations = list;
        this.locals = interfaceC3821e3;
        this.nestedReferences = list2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final C3796b getAnchor() {
        return this.anchor;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final InterfaceC3944w0 getComposition() {
        return this.composition;
    }

    public final C3799b2<Object> c() {
        return this.content;
    }

    public final List<s<C3898p3, Object>> d() {
        return this.invalidations;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final InterfaceC3821e3 getLocals() {
        return this.locals;
    }

    public final List<C3820e2> f() {
        return this.nestedReferences;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Object getParameter() {
        return this.parameter;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final C3906q4 getSlotTable() {
        return this.slotTable;
    }

    public final void i(List<? extends s<C3898p3, ? extends Object>> list) {
        this.invalidations = list;
    }
}
