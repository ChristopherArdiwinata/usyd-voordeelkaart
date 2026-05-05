package androidx.compose.ui.platform;

import android.view.View;
import androidx.compose.ui.platform.f3;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: ViewCompositionStrategy.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 \u00062\u00020\u0001:\u0003\u0006\b\tJ\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/platform/f3;", "", "Landroidx/compose/ui/platform/a;", "view", "Lkotlin/Function0;", "Ll30/j0;", "a", "(Landroidx/compose/ui/platform/a;)Lz30/a;", "c", "b", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface f3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f4565a;

    /* JADX INFO: renamed from: androidx.compose.ui.platform.f3$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ViewCompositionStrategy.android.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Landroidx/compose/ui/platform/f3$a;", "", "<init>", "()V", "Landroidx/compose/ui/platform/f3;", "a", "()Landroidx/compose/ui/platform/f3;", "Default", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f4565a = new Companion();

        private Companion() {
        }

        public final f3 a() {
            return c.f4570b;
        }
    }

    z30.a<l30.j0> a(a view);

    /* JADX INFO: compiled from: ViewCompositionStrategy.android.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/platform/f3$b;", "Landroidx/compose/ui/platform/f3;", "<init>", "()V", "Landroidx/compose/ui/platform/a;", "view", "Lkotlin/Function0;", "Ll30/j0;", "a", "(Landroidx/compose/ui/platform/a;)Lz30/a;", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements f3 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f4566b = new b();

        /* JADX INFO: compiled from: ViewCompositionStrategy.android.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
        static final class a extends kotlin.jvm.internal.u implements z30.a<l30.j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.platform.a f4567b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ ViewOnAttachStateChangeListenerC0039b f4568c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(androidx.compose.ui.platform.a aVar, ViewOnAttachStateChangeListenerC0039b viewOnAttachStateChangeListenerC0039b) {
                super(0);
                this.f4567b = aVar;
                this.f4568c = viewOnAttachStateChangeListenerC0039b;
            }

            public final void a() {
                this.f4567b.removeOnAttachStateChangeListener(this.f4568c);
            }

            @Override // z30.a
            public /* bridge */ /* synthetic */ l30.j0 invoke() {
                a();
                return l30.j0.f45804a;
            }
        }

        private b() {
        }

        @Override // androidx.compose.ui.platform.f3
        public z30.a<l30.j0> a(androidx.compose.ui.platform.a view) {
            ViewOnAttachStateChangeListenerC0039b viewOnAttachStateChangeListenerC0039b = new ViewOnAttachStateChangeListenerC0039b(view);
            view.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC0039b);
            return new a(view, viewOnAttachStateChangeListenerC0039b);
        }

        /* JADX INFO: renamed from: androidx.compose.ui.platform.f3$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ViewCompositionStrategy.android.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"androidx/compose/ui/platform/f3$b$b", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "v", "Ll30/j0;", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class ViewOnAttachStateChangeListenerC0039b implements View.OnAttachStateChangeListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.platform.a f4569a;

            ViewOnAttachStateChangeListenerC0039b(androidx.compose.ui.platform.a aVar) {
                this.f4569a = aVar;
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View v11) {
                this.f4569a.e();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View v11) {
            }
        }
    }

    /* JADX INFO: compiled from: ViewCompositionStrategy.android.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/platform/f3$c;", "Landroidx/compose/ui/platform/f3;", "<init>", "()V", "Landroidx/compose/ui/platform/a;", "view", "Lkotlin/Function0;", "Ll30/j0;", "a", "(Landroidx/compose/ui/platform/a;)Lz30/a;", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements f3 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f4570b = new c();

        /* JADX INFO: compiled from: ViewCompositionStrategy.android.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
        static final class a extends kotlin.jvm.internal.u implements z30.a<l30.j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.platform.a f4571b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ b f4572c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ t7.b f4573d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(androidx.compose.ui.platform.a aVar, b bVar, t7.b bVar2) {
                super(0);
                this.f4571b = aVar;
                this.f4572c = bVar;
                this.f4573d = bVar2;
            }

            public final void a() {
                this.f4571b.removeOnAttachStateChangeListener(this.f4572c);
                t7.a.g(this.f4571b, this.f4573d);
            }

            @Override // z30.a
            public /* bridge */ /* synthetic */ l30.j0 invoke() {
                a();
                return l30.j0.f45804a;
            }
        }

        private c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(androidx.compose.ui.platform.a aVar) {
            aVar.e();
        }

        @Override // androidx.compose.ui.platform.f3
        public z30.a<l30.j0> a(final androidx.compose.ui.platform.a view) {
            b bVar = new b(view);
            view.addOnAttachStateChangeListener(bVar);
            t7.b bVar2 = new t7.b() { // from class: androidx.compose.ui.platform.g3
                @Override // t7.b
                public final void a() {
                    f3.c.c(view);
                }
            };
            t7.a.a(view, bVar2);
            return new a(view, bVar, bVar2);
        }

        /* JADX INFO: compiled from: ViewCompositionStrategy.android.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"androidx/compose/ui/platform/f3$c$b", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "v", "Ll30/j0;", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class b implements View.OnAttachStateChangeListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.platform.a f4574a;

            b(androidx.compose.ui.platform.a aVar) {
                this.f4574a = aVar;
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View v11) {
                if (t7.a.f(this.f4574a)) {
                    return;
                }
                this.f4574a.e();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View v11) {
            }
        }
    }
}
