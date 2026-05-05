package androidx.compose.ui.viewinterop;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.view.LifecycleOwner;
import com.adyen.threeds2.R;
import kotlin.AbstractC3818e0;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import n5.g;
import n5.q1;
import z30.p;

/* JADX INFO: compiled from: AndroidView.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aM\u0010\t\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0002H\u0007¢\u0006\u0004\b\t\u0010\n\u001a{\u0010\r\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00022\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u00022\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0002H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a3\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u0002H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a[\u0010 \u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00100\u00132\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!\u001a#\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\"\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0010H\u0002¢\u0006\u0004\b#\u0010$\"#\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b&\u0010'¨\u0006)"}, d2 = {"Landroid/view/View;", "T", "Lkotlin/Function1;", "Landroid/content/Context;", "factory", "Lo4/m;", "modifier", "Ll30/j0;", "update", "a", "(Lz30/l;Lo4/m;Lz30/l;Lz3/q;II)V", "onReset", "onRelease", "b", "(Lz30/l;Lo4/m;Lz30/l;Lz30/l;Lz30/l;Lz3/q;II)V", "Lkotlin/Function0;", "Ln5/j0;", "d", "(Lz30/l;Lz3/q;I)Lz30/a;", "Lz3/z5;", "", "compositeKeyHash", "Ll6/e;", "density", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lba/h;", "savedStateRegistryOwner", "Ll6/u;", "layoutDirection", "Lz3/o0;", "compositionLocalMap", "g", "(Lz3/q;Lo4/m;ILl6/e;Landroidx/lifecycle/LifecycleOwner;Lba/h;Ll6/u;Lz3/o0;)V", "Landroidx/compose/ui/viewinterop/o;", "f", "(Ln5/j0;)Landroidx/compose/ui/viewinterop/o;", "Lz30/l;", "e", "()Lz30/l;", "NoOpUpdate", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final z30.l<View, j0> f5072a = h.f5090b;

    /* JADX INFO: compiled from: AndroidView.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends u implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<Context, T> f5073b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ o4.m f5074c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.l<T, j0> f5075d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f5076e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f5077f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(z30.l<? super Context, ? extends T> lVar, o4.m mVar, z30.l<? super T, j0> lVar2, int i11, int i12) {
            super(2);
            this.f5073b = lVar;
            this.f5074c = mVar;
            this.f5075d = lVar2;
            this.f5076e = i11;
            this.f5077f = i12;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            e.a(this.f5073b, this.f5074c, this.f5075d, interfaceC3901q, C3905q3.a(this.f5076e | 1), this.f5077f);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: AndroidView.android.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroid/view/View;", "T", "Ln5/j0;", "Lkotlin/Function1;", "Ll30/j0;", "it", "a", "(Ln5/j0;Lz30/l;)V"}, k = 3, mv = {2, 0, 0})
    static final class b<T> extends u implements p<n5.j0, z30.l<? super T, ? extends j0>, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f5078b = new b();

        b() {
            super(2);
        }

        public final void a(n5.j0 j0Var, z30.l<? super T, j0> lVar) {
            e.f(j0Var).setResetBlock(lVar);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(n5.j0 j0Var, Object obj) {
            a(j0Var, (z30.l) obj);
            return j0.f45804a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: AndroidView.android.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroid/view/View;", "T", "Ln5/j0;", "Lkotlin/Function1;", "Ll30/j0;", "it", "a", "(Ln5/j0;Lz30/l;)V"}, k = 3, mv = {2, 0, 0})
    static final class c<T> extends u implements p<n5.j0, z30.l<? super T, ? extends j0>, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f5079b = new c();

        c() {
            super(2);
        }

        public final void a(n5.j0 j0Var, z30.l<? super T, j0> lVar) {
            e.f(j0Var).setUpdateBlock(lVar);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(n5.j0 j0Var, Object obj) {
            a(j0Var, (z30.l) obj);
            return j0.f45804a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: AndroidView.android.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroid/view/View;", "T", "Ln5/j0;", "Lkotlin/Function1;", "Ll30/j0;", "it", "a", "(Ln5/j0;Lz30/l;)V"}, k = 3, mv = {2, 0, 0})
    static final class d<T> extends u implements p<n5.j0, z30.l<? super T, ? extends j0>, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f5080b = new d();

        d() {
            super(2);
        }

        public final void a(n5.j0 j0Var, z30.l<? super T, j0> lVar) {
            e.f(j0Var).setReleaseBlock(lVar);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(n5.j0 j0Var, Object obj) {
            a(j0Var, (z30.l) obj);
            return j0.f45804a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: androidx.compose.ui.viewinterop.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AndroidView.android.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroid/view/View;", "T", "Ln5/j0;", "Lkotlin/Function1;", "Ll30/j0;", "it", "a", "(Ln5/j0;Lz30/l;)V"}, k = 3, mv = {2, 0, 0})
    static final class C0053e<T> extends u implements p<n5.j0, z30.l<? super T, ? extends j0>, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final C0053e f5081b = new C0053e();

        C0053e() {
            super(2);
        }

        public final void a(n5.j0 j0Var, z30.l<? super T, j0> lVar) {
            e.f(j0Var).setUpdateBlock(lVar);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(n5.j0 j0Var, Object obj) {
            a(j0Var, (z30.l) obj);
            return j0.f45804a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: AndroidView.android.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroid/view/View;", "T", "Ln5/j0;", "Lkotlin/Function1;", "Ll30/j0;", "it", "a", "(Ln5/j0;Lz30/l;)V"}, k = 3, mv = {2, 0, 0})
    static final class f<T> extends u implements p<n5.j0, z30.l<? super T, ? extends j0>, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final f f5082b = new f();

        f() {
            super(2);
        }

        public final void a(n5.j0 j0Var, z30.l<? super T, j0> lVar) {
            e.f(j0Var).setReleaseBlock(lVar);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(n5.j0 j0Var, Object obj) {
            a(j0Var, (z30.l) obj);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AndroidView.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g extends u implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<Context, T> f5083b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ o4.m f5084c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.l<T, j0> f5085d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.l<T, j0> f5086e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ z30.l<T, j0> f5087f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f5088g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f5089h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        g(z30.l<? super Context, ? extends T> lVar, o4.m mVar, z30.l<? super T, j0> lVar2, z30.l<? super T, j0> lVar3, z30.l<? super T, j0> lVar4, int i11, int i12) {
            super(2);
            this.f5083b = lVar;
            this.f5084c = mVar;
            this.f5085d = lVar2;
            this.f5086e = lVar3;
            this.f5087f = lVar4;
            this.f5088g = i11;
            this.f5089h = i12;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            e.b(this.f5083b, this.f5084c, this.f5085d, this.f5086e, this.f5087f, interfaceC3901q, C3905q3.a(this.f5088g | 1), this.f5089h);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AndroidView.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ln5/j0;", "a", "()Ln5/j0;"}, k = 3, mv = {2, 0, 0})
    static final class i extends u implements z30.a<n5.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f5091b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.l<Context, T> f5092c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AbstractC3818e0 f5093d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ k4.p f5094e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f5095f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ View f5096g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        i(Context context, z30.l<? super Context, ? extends T> lVar, AbstractC3818e0 abstractC3818e0, k4.p pVar, int i11, View view) {
            super(0);
            this.f5091b = context;
            this.f5092c = lVar;
            this.f5093d = abstractC3818e0;
            this.f5094e = pVar;
            this.f5095f = i11;
            this.f5096g = view;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n5.j0 invoke() {
            Context context = this.f5091b;
            z30.l<Context, T> lVar = this.f5092c;
            AbstractC3818e0 abstractC3818e0 = this.f5093d;
            k4.p pVar = this.f5094e;
            int i11 = this.f5095f;
            KeyEvent.Callback callback = this.f5096g;
            s.g(callback, "null cannot be cast to non-null type androidx.compose.ui.node.Owner");
            return new o(context, lVar, abstractC3818e0, pVar, i11, (q1) callback).getLayoutNode();
        }
    }

    /* JADX INFO: compiled from: AndroidView.android.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ln5/j0;", "Lo4/m;", "it", "Ll30/j0;", "a", "(Ln5/j0;Lo4/m;)V"}, k = 3, mv = {2, 0, 0})
    static final class j extends u implements p<n5.j0, o4.m, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final j f5097b = new j();

        j() {
            super(2);
        }

        public final void a(n5.j0 j0Var, o4.m mVar) {
            e.f(j0Var).setModifier(mVar);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(n5.j0 j0Var, o4.m mVar) {
            a(j0Var, mVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AndroidView.android.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ln5/j0;", "Ll6/e;", "it", "Ll30/j0;", "a", "(Ln5/j0;Ll6/e;)V"}, k = 3, mv = {2, 0, 0})
    static final class k extends u implements p<n5.j0, l6.e, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final k f5098b = new k();

        k() {
            super(2);
        }

        public final void a(n5.j0 j0Var, l6.e eVar) {
            e.f(j0Var).setDensity(eVar);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(n5.j0 j0Var, l6.e eVar) {
            a(j0Var, eVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AndroidView.android.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ln5/j0;", "Landroidx/lifecycle/LifecycleOwner;", "it", "Ll30/j0;", "a", "(Ln5/j0;Landroidx/lifecycle/LifecycleOwner;)V"}, k = 3, mv = {2, 0, 0})
    static final class l extends u implements p<n5.j0, LifecycleOwner, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final l f5099b = new l();

        l() {
            super(2);
        }

        public final void a(n5.j0 j0Var, LifecycleOwner lifecycleOwner) {
            e.f(j0Var).setLifecycleOwner(lifecycleOwner);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(n5.j0 j0Var, LifecycleOwner lifecycleOwner) {
            a(j0Var, lifecycleOwner);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AndroidView.android.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ln5/j0;", "Lba/h;", "it", "Ll30/j0;", "a", "(Ln5/j0;Lba/h;)V"}, k = 3, mv = {2, 0, 0})
    static final class m extends u implements p<n5.j0, ba.h, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final m f5100b = new m();

        m() {
            super(2);
        }

        public final void a(n5.j0 j0Var, ba.h hVar) {
            e.f(j0Var).setSavedStateRegistryOwner(hVar);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(n5.j0 j0Var, ba.h hVar) {
            a(j0Var, hVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AndroidView.android.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ln5/j0;", "Ll6/u;", "it", "Ll30/j0;", "a", "(Ln5/j0;Ll6/u;)V"}, k = 3, mv = {2, 0, 0})
    static final class n extends u implements p<n5.j0, l6.u, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final n f5101b = new n();

        /* JADX INFO: compiled from: AndroidView.android.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f5102a;

            static {
                int[] iArr = new int[l6.u.values().length];
                try {
                    iArr[l6.u.Ltr.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[l6.u.Rtl.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f5102a = iArr;
            }
        }

        n() {
            super(2);
        }

        public final void a(n5.j0 j0Var, l6.u uVar) {
            o oVarF = e.f(j0Var);
            int i11 = a.f5102a[uVar.ordinal()];
            int i12 = 1;
            if (i11 == 1) {
                i12 = 0;
            } else if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            oVarF.setLayoutDirection(i12);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(n5.j0 j0Var, l6.u uVar) {
            a(j0Var, uVar);
            return j0.f45804a;
        }
    }

    public static final <T extends View> void a(z30.l<? super Context, ? extends T> lVar, o4.m mVar, z30.l<? super T, j0> lVar2, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        int i13;
        o4.m mVar2;
        z30.l<? super T, j0> lVar3;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1783766393);
        if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.G(lVar) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i14 = i12 & 2;
        if (i14 != 0) {
            i13 |= 48;
        } else if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.X(mVar) ? 32 : 16;
        }
        int i15 = i12 & 4;
        if (i15 != 0) {
            i13 |= 384;
        } else if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(lVar2) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            if (i14 != 0) {
                mVar = o4.m.INSTANCE;
            }
            o4.m mVar3 = mVar;
            z30.l<? super T, j0> lVar4 = i15 != 0 ? f5072a : lVar2;
            if (C3804c0.m()) {
                C3804c0.q(-1783766393, i13, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:104)");
            }
            b(lVar, mVar3, null, f5072a, lVar4, interfaceC3901qJ, (i13 & 14) | 3072 | (i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | (57344 & (i13 << 6)), 4);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar2 = mVar3;
            lVar3 = lVar4;
        } else {
            interfaceC3901qJ.N();
            mVar2 = mVar;
            lVar3 = lVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new a(lVar, mVar2, lVar3, i11, i12));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T extends android.view.View> void b(z30.l<? super android.content.Context, ? extends T> r23, o4.m r24, z30.l<? super T, l30.j0> r25, z30.l<? super T, l30.j0> r26, z30.l<? super T, l30.j0> r27, kotlin.InterfaceC3901q r28, int r29, int r30) {
        /*
            Method dump skipped, instruction units count: 423
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.viewinterop.e.b(z30.l, o4.m, z30.l, z30.l, z30.l, z3.q, int, int):void");
    }

    private static final <T extends View> z30.a<n5.j0> d(z30.l<? super Context, ? extends T> lVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(2030558801, i11, -1, "androidx.compose.ui.viewinterop.createAndroidViewNodeFactory (AndroidView.android.kt:252)");
        }
        int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
        Context context = (Context) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.d());
        AbstractC3818e0 abstractC3818e0E = C3873m.e(interfaceC3901q, 0);
        k4.p pVar = (k4.p) interfaceC3901q.Q(k4.s.g());
        View view = (View) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.h());
        boolean zG = interfaceC3901q.G(context) | ((((i11 & 14) ^ 6) > 4 && interfaceC3901q.X(lVar)) || (i11 & 6) == 4) | interfaceC3901q.G(abstractC3818e0E) | interfaceC3901q.G(pVar) | interfaceC3901q.d(iHashCode) | interfaceC3901q.G(view);
        Object objE = interfaceC3901q.E();
        if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
            Object iVar = new i(context, lVar, abstractC3818e0E, pVar, iHashCode, view);
            interfaceC3901q.w(iVar);
            objE = iVar;
        }
        z30.a<n5.j0> aVar = (z30.a) objE;
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return aVar;
    }

    public static final z30.l<View, j0> e() {
        return f5072a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T extends View> o<T> f(n5.j0 j0Var) {
        androidx.compose.ui.viewinterop.b interopViewFactoryHolder = j0Var.getInteropViewFactoryHolder();
        if (interopViewFactoryHolder != null) {
            return (o) interopViewFactoryHolder;
        }
        k5.a.d("Required value was null.");
        throw new KotlinNothingValueException();
    }

    private static final <T extends View> void g(InterfaceC3901q interfaceC3901q, o4.m mVar, int i11, l6.e eVar, LifecycleOwner lifecycleOwner, ba.h hVar, l6.u uVar, InterfaceC3888o0 interfaceC3888o0) {
        g.Companion companion = n5.g.INSTANCE;
        C3970z5.i(interfaceC3901q, interfaceC3888o0, companion.f());
        C3970z5.i(interfaceC3901q, mVar, j.f5097b);
        C3970z5.i(interfaceC3901q, eVar, k.f5098b);
        C3970z5.i(interfaceC3901q, lifecycleOwner, l.f5099b);
        C3970z5.i(interfaceC3901q, hVar, m.f5100b);
        C3970z5.i(interfaceC3901q, uVar, n.f5101b);
        C3970z5.d(interfaceC3901q, Integer.valueOf(i11), companion.c());
    }

    /* JADX INFO: compiled from: AndroidView.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroid/view/View;", "Ll30/j0;", "a", "(Landroid/view/View;)V"}, k = 3, mv = {2, 0, 0})
    static final class h extends u implements z30.l<View, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final h f5090b = new h();

        h() {
            super(1);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(View view) {
            a(view);
            return j0.f45804a;
        }

        public final void a(View view) {
        }
    }
}
