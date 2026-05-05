package androidx.compose.ui.viewinterop;

import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import androidx.compose.ui.platform.l3;
import com.adyen.threeds2.R;
import k4.p;
import kotlin.AbstractC3818e0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.u;
import l30.j0;
import n5.q1;

/* JADX INFO: compiled from: AndroidView.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\u00020\u0004BI\b\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00028\u0000\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013BK\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0014\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u0019R\u0014\u0010\t\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0018R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R(\u0010.\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010(8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b*\u0010+\"\u0004\b,\u0010-RB\u00105\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00170\u00142\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00170\u00148\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104RB\u00109\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00170\u00142\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00170\u00148\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00100\u001a\u0004\b7\u00102\"\u0004\b8\u00104RB\u0010=\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00170\u00142\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00170\u00148\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b:\u00100\u001a\u0004\b;\u00102\"\u0004\b<\u00104R\u0014\u0010@\u001a\u00020\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?¨\u0006A"}, d2 = {"Landroidx/compose/ui/viewinterop/o;", "Landroid/view/View;", "T", "Landroidx/compose/ui/viewinterop/b;", "Landroidx/compose/ui/platform/l3;", "Landroid/content/Context;", "context", "Lz3/e0;", "parentContext", "typedView", "Lg5/b;", "dispatcher", "Lk4/p;", "saveStateRegistry", "", "compositeKeyHash", "Ln5/q1;", "owner", "<init>", "(Landroid/content/Context;Lz3/e0;Landroid/view/View;Lg5/b;Lk4/p;ILn5/q1;)V", "Lkotlin/Function1;", "factory", "(Landroid/content/Context;Lz30/l;Lz3/e0;Lk4/p;ILn5/q1;)V", "Ll30/j0;", "I", "()V", "J", "Q", "Landroid/view/View;", "d1", "Lg5/b;", "getDispatcher", "()Lg5/b;", "s1", "Lk4/p;", "x1", "", "y1", "Ljava/lang/String;", "saveStateKey", "Lk4/p$a;", "value", "W1", "Lk4/p$a;", "setSavableRegistryEntry", "(Lk4/p$a;)V", "savableRegistryEntry", "X1", "Lz30/l;", "getUpdateBlock", "()Lz30/l;", "setUpdateBlock", "(Lz30/l;)V", "updateBlock", "Y1", "getResetBlock", "setResetBlock", "resetBlock", "Z1", "getReleaseBlock", "setReleaseBlock", "releaseBlock", "getViewRoot", "()Landroid/view/View;", "viewRoot", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o<T extends View> extends androidx.compose.ui.viewinterop.b implements l3 {

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final T typedView;

    /* JADX INFO: renamed from: W1, reason: from kotlin metadata */
    private p.a savableRegistryEntry;

    /* JADX INFO: renamed from: X1, reason: from kotlin metadata */
    private z30.l<? super T, j0> updateBlock;

    /* JADX INFO: renamed from: Y1, reason: from kotlin metadata */
    private z30.l<? super T, j0> resetBlock;

    /* JADX INFO: renamed from: Z1, reason: from kotlin metadata */
    private z30.l<? super T, j0> releaseBlock;

    /* JADX INFO: renamed from: d1, reason: collision with root package name and from kotlin metadata */
    private final g5.b dispatcher;

    /* JADX INFO: renamed from: s1, reason: collision with root package name and from kotlin metadata */
    private final p saveStateRegistry;

    /* JADX INFO: renamed from: x1, reason: collision with root package name and from kotlin metadata */
    private final int compositeKeyHash;

    /* JADX INFO: renamed from: y1, reason: collision with root package name and from kotlin metadata */
    private final String saveStateKey;

    /* JADX INFO: compiled from: AndroidView.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends u implements z30.a<Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o<T> f5128b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(o<T> oVar) {
            super(0);
            this.f5128b = oVar;
        }

        @Override // z30.a
        public final Object invoke() {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            ((o) this.f5128b).typedView.saveHierarchyState(sparseArray);
            return sparseArray;
        }
    }

    /* JADX INFO: compiled from: AndroidView.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class b extends u implements z30.a<j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o<T> f5129b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(o<T> oVar) {
            super(0);
            this.f5129b = oVar;
        }

        public final void a() {
            this.f5129b.getReleaseBlock().invoke(((o) this.f5129b).typedView);
            this.f5129b.J();
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AndroidView.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class c extends u implements z30.a<j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o<T> f5130b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(o<T> oVar) {
            super(0);
            this.f5130b = oVar;
        }

        public final void a() {
            this.f5130b.getResetBlock().invoke(((o) this.f5130b).typedView);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AndroidView.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class d extends u implements z30.a<j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o<T> f5131b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(o<T> oVar) {
            super(0);
            this.f5131b = oVar;
        }

        public final void a() {
            this.f5131b.getUpdateBlock().invoke(((o) this.f5131b).typedView);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    private o(Context context, AbstractC3818e0 abstractC3818e0, T t11, g5.b bVar, p pVar, int i11, q1 q1Var) {
        super(context, abstractC3818e0, i11, bVar, t11, q1Var);
        this.typedView = t11;
        this.dispatcher = bVar;
        this.saveStateRegistry = pVar;
        this.compositeKeyHash = i11;
        setClipChildren(false);
        String strValueOf = String.valueOf(i11);
        this.saveStateKey = strValueOf;
        Object objF = pVar != null ? pVar.f(strValueOf) : null;
        SparseArray<Parcelable> sparseArray = objF instanceof SparseArray ? (SparseArray) objF : null;
        if (sparseArray != null) {
            t11.restoreHierarchyState(sparseArray);
        }
        I();
        this.updateBlock = e.e();
        this.resetBlock = e.e();
        this.releaseBlock = e.e();
    }

    private final void I() {
        p pVar = this.saveStateRegistry;
        if (pVar != null) {
            setSavableRegistryEntry(pVar.b(this.saveStateKey, new a(this)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J() {
        setSavableRegistryEntry(null);
    }

    private final void setSavableRegistryEntry(p.a aVar) {
        p.a aVar2 = this.savableRegistryEntry;
        if (aVar2 != null) {
            aVar2.a();
        }
        this.savableRegistryEntry = aVar;
    }

    public final g5.b getDispatcher() {
        return this.dispatcher;
    }

    public final z30.l<T, j0> getReleaseBlock() {
        return this.releaseBlock;
    }

    public final z30.l<T, j0> getResetBlock() {
        return this.resetBlock;
    }

    @Override // androidx.compose.ui.platform.l3
    public /* bridge */ /* synthetic */ androidx.compose.ui.platform.a getSubCompositionView() {
        return super.getSubCompositionView();
    }

    public final z30.l<T, j0> getUpdateBlock() {
        return this.updateBlock;
    }

    public final void setReleaseBlock(z30.l<? super T, j0> lVar) {
        this.releaseBlock = lVar;
        setRelease(new b(this));
    }

    public final void setResetBlock(z30.l<? super T, j0> lVar) {
        this.resetBlock = lVar;
        setReset(new c(this));
    }

    public final void setUpdateBlock(z30.l<? super T, j0> lVar) {
        this.updateBlock = lVar;
        setUpdate(new d(this));
    }

    /* synthetic */ o(Context context, AbstractC3818e0 abstractC3818e0, View view, g5.b bVar, p pVar, int i11, q1 q1Var, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : abstractC3818e0, view, (i12 & 8) != 0 ? new g5.b() : bVar, pVar, i11, q1Var);
    }

    public o(Context context, z30.l<? super Context, ? extends T> lVar, AbstractC3818e0 abstractC3818e0, p pVar, int i11, q1 q1Var) {
        this(context, abstractC3818e0, lVar.invoke(context), null, pVar, i11, q1Var, 8, null);
    }

    @Override // androidx.compose.ui.platform.l3
    public View getViewRoot() {
        return this;
    }
}
