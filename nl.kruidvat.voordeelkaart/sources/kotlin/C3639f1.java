package kotlin;

import androidx.compose.runtime.snapshots.g;
import com.adyen.threeds2.R;
import kotlin.C3656j1;
import kotlin.C3886n5;
import kotlin.InterfaceC2436q1;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;
import l30.j0;
import s2.e;
import z30.l;

/* JADX INFO: renamed from: x2.f1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyLayoutPinnableItem.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0019\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0013R\"\u0010\u001b\u001a\u00020\u00148\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u0016R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001eR\u0016\u0010\"\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010!R/\u0010)\u001a\u0004\u0018\u00010\u00012\b\u0010#\u001a\u0004\u0018\u00010\u00018B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b\u001c\u0010&\"\u0004\b'\u0010(R(\u0010+\u001a\u0004\u0018\u00010\u00012\b\u0010*\u001a\u0004\u0018\u00010\u00018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010&\"\u0004\b$\u0010(¨\u0006,"}, d2 = {"Lx2/f1;", "Ll5/q1;", "Ll5/q1$a;", "Lx2/j1$a;", "", "key", "Lx2/j1;", "pinnedItemList", "<init>", "(Ljava/lang/Object;Lx2/j1;)V", "b", "()Ll5/q1$a;", "Ll30/j0;", "a", "()V", "e", "Ljava/lang/Object;", "getKey", "()Ljava/lang/Object;", "Lx2/j1;", "", "c", "I", "getIndex", "()I", "f", "(I)V", "index", "d", "pinsCount", "Ll5/q1$a;", "parentHandle", "", "Z", "isDisposed", "<set-?>", "g", "Lz3/i2;", "()Ll5/q1;", "h", "(Ll5/q1;)V", "_parentPinnableContainer", "value", "parentPinnableContainer", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C3639f1 implements InterfaceC2436q1, InterfaceC2436q1.a, C3656j1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Object key;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final C3656j1 pinnedItemList;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int pinsCount;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private InterfaceC2436q1.a parentHandle;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean isDisposed;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int index = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 _parentPinnableContainer = C3886n5.e(null, null, 2, null);

    public C3639f1(Object obj, C3656j1 c3656j1) {
        this.key = obj;
        this.pinnedItemList = c3656j1;
    }

    private final InterfaceC2436q1 d() {
        return (InterfaceC2436q1) this._parentPinnableContainer.getValue();
    }

    private final void h(InterfaceC2436q1 interfaceC2436q1) {
        this._parentPinnableContainer.setValue(interfaceC2436q1);
    }

    @Override // kotlin.InterfaceC2436q1.a
    public void a() {
        if (this.isDisposed) {
            return;
        }
        if (!(this.pinsCount > 0)) {
            e.c("Release should only be called once");
        }
        int i11 = this.pinsCount - 1;
        this.pinsCount = i11;
        if (i11 == 0) {
            this.pinnedItemList.j(this);
            InterfaceC2436q1.a aVar = this.parentHandle;
            if (aVar != null) {
                aVar.a();
            }
            this.parentHandle = null;
        }
    }

    @Override // kotlin.InterfaceC2436q1
    public InterfaceC2436q1.a b() {
        if (this.isDisposed) {
            e.c("Pin should not be called on an already disposed item ");
        }
        if (this.pinsCount == 0) {
            this.pinnedItemList.h(this);
            InterfaceC2436q1 interfaceC2436q1C = c();
            this.parentHandle = interfaceC2436q1C != null ? interfaceC2436q1C.b() : null;
        }
        this.pinsCount++;
        return this;
    }

    public final InterfaceC2436q1 c() {
        return d();
    }

    public final void e() {
        this.isDisposed = true;
    }

    public void f(int i11) {
        this.index = i11;
    }

    public final void g(InterfaceC2436q1 interfaceC2436q1) {
        g.Companion companion = g.INSTANCE;
        g gVarD = companion.d();
        l<Object, j0> lVarG = gVarD != null ? gVarD.g() : null;
        g gVarE = companion.e(gVarD);
        try {
            if (interfaceC2436q1 != d()) {
                h(interfaceC2436q1);
                if (this.pinsCount > 0) {
                    InterfaceC2436q1.a aVar = this.parentHandle;
                    if (aVar != null) {
                        aVar.a();
                    }
                    this.parentHandle = interfaceC2436q1 != null ? interfaceC2436q1.b() : null;
                }
            }
            j0 j0Var = j0.f45804a;
            companion.l(gVarD, gVarE, lVarG);
        } catch (Throwable th2) {
            companion.l(gVarD, gVarE, lVarG);
            throw th2;
        }
    }

    @Override // kotlin.C3656j1.a
    public int getIndex() {
        return this.index;
    }

    @Override // kotlin.C3656j1.a
    public Object getKey() {
        return this.key;
    }
}
