package h3;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import com.adyen.threeds2.R;
import f3.TextContextMenuData;
import f3.TextContextMenuItem;
import f3.TextContextMenuRemoteActionItem;
import h3.k;
import java.util.List;
import kotlin.C2375b0;
import kotlin.InterfaceC2371a0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import n2.c2;

/* JADX INFO: compiled from: AndroidTextContextMenuToolbarProvider.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001:\u0002!'B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0017JM\u0010\u001f\u001a\u00028\u0000\"\b\b\u0000\u0010\u0019*\u00020\u0018\"\b\b\u0001\u0010\u001a*\u00020\u00182\u0006\u0010\u001b\u001a\u00028\u00012\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u001c0\u00042\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010!\u001a\u00020\u001c2\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u001c¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u001c¢\u0006\u0004\b%\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010&R\"\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R \u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u001c0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010(R \u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u001c0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010(R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010>\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010@\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010=¨\u0006A"}, d2 = {"Lh3/k;", "Lj3/k;", "Landroid/view/View;", "view", "Lkotlin/Function1;", "Lh3/s0;", "callbackInjector", "Lkotlin/Function0;", "Ll5/a0;", "coordinatesProvider", "<init>", "(Landroid/view/View;Lz30/l;Lz30/a;)V", "Lh3/k$b;", "session", "Lj3/j;", "dataProvider", "t", "(Lh3/k$b;Lj3/j;)Lh3/s0;", "Lf3/c;", "z", "(Lj3/j;)Lf3/c;", "Lu4/g;", "x", "(Lj3/j;)Lu4/g;", "", "T", m20.a.f49005b, "scope", "Ll30/j0;", "onValueChanged", "block", "B", "(Ljava/lang/Object;Lz30/l;Lz30/a;)Ljava/lang/Object;", "a", "(Lj3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "()V", "w", "Landroid/view/View;", "b", "Lz30/l;", "c", "Lz30/a;", "Ln2/c2;", "d", "Ln2/c2;", "mutatorMutex", "Landroidx/compose/runtime/snapshots/k;", "e", "Landroidx/compose/runtime/snapshots/k;", "snapshotStateObserver", "f", "onDataChange", "g", "onPositionChange", "Landroid/view/ActionMode;", "h", "Landroid/view/ActionMode;", "actionMode", "Ljava/lang/Runnable;", "i", "Ljava/lang/Runnable;", "startActionModeRunnable", "j", "finishActionModeRunnable", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k implements j3.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final View view;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final z30.l<s0, s0> callbackInjector;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final z30.a<InterfaceC2371a0> coordinatesProvider;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final c2 mutatorMutex = new c2();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final androidx.compose.runtime.snapshots.k snapshotStateObserver = new androidx.compose.runtime.snapshots.k(new z30.l() { // from class: h3.a
        @Override // z30.l
        public final Object invoke(Object obj) {
            return k.F(this.f34115a, (z30.a) obj);
        }
    });

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final z30.l<Object, l30.j0> onDataChange = new z30.l() { // from class: h3.b
        @Override // z30.l
        public final Object invoke(Object obj) {
            return k.D(this.f34121a, obj);
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final z30.l<Object, l30.j0> onPositionChange = new z30.l() { // from class: h3.c
        @Override // z30.l
        public final Object invoke(Object obj) {
            return k.E(this.f34126a, obj);
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private ActionMode actionMode;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private Runnable startActionModeRunnable;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private Runnable finishActionModeRunnable;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AndroidTextContextMenuToolbarProvider.android.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010 R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\"R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010'\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Lh3/k$a;", "Lh3/s0;", "Lf3/g;", "session", "Lkotlin/Function0;", "Lf3/c;", "dataBuilder", "Lu4/g;", "positioner", "Landroid/view/View;", "view", "<init>", "(Lf3/g;Lz30/a;Lz30/a;Landroid/view/View;)V", "Landroid/view/Menu;", "menu", "", "c", "(Landroid/view/Menu;)Z", "Landroid/view/ActionMode;", "mode", "a", "(Landroid/view/ActionMode;Landroid/view/View;)Lu4/g;", "onCreateActionMode", "(Landroid/view/ActionMode;Landroid/view/Menu;)Z", "onPrepareActionMode", "Landroid/view/MenuItem;", "item", "onActionItemClicked", "(Landroid/view/ActionMode;Landroid/view/MenuItem;)Z", "Ll30/j0;", "onDestroyActionMode", "(Landroid/view/ActionMode;)V", "Lf3/g;", "b", "Lz30/a;", "d", "Landroid/view/View;", "e", "Lf3/c;", "previousData", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements s0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final f3.g session;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final z30.a<TextContextMenuData> dataBuilder;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private z30.a<u4.g> positioner;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final View view;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private TextContextMenuData previousData;

        public a(f3.g gVar, z30.a<TextContextMenuData> aVar, z30.a<u4.g> aVar2, View view) {
            this.session = gVar;
            this.dataBuilder = aVar;
            this.positioner = aVar2;
            this.view = view;
        }

        private final boolean c(Menu menu) {
            TextContextMenuData textContextMenuDataInvoke = this.dataBuilder.invoke();
            if (kotlin.jvm.internal.s.e(textContextMenuDataInvoke, this.previousData)) {
                return false;
            }
            menu.clear();
            List<f3.b> listB = textContextMenuDataInvoke.b();
            int size = listB.size();
            int i11 = 1;
            int i12 = 1;
            for (int i13 = 0; i13 < size; i13++) {
                final f3.b bVar = listB.get(i13);
                if (bVar instanceof TextContextMenuItem) {
                    int i14 = i11 + 1;
                    MenuItem menuItemAdd = menu.add(i12, i11, i11, ((TextContextMenuItem) bVar).getLabel());
                    menuItemAdd.setShowAsAction(2);
                    menuItemAdd.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: h3.j
                        @Override // android.view.MenuItem.OnMenuItemClickListener
                        public final boolean onMenuItemClick(MenuItem menuItem) {
                            return k.a.d(bVar, this, menuItem);
                        }
                    });
                    i11 = i14;
                } else if (bVar instanceof TextContextMenuRemoteActionItem) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        TextContextMenuRemoteActionItem textContextMenuRemoteActionItem = (TextContextMenuRemoteActionItem) bVar;
                        j1.f34171a.e(menu, i11, this.view.getContext(), textContextMenuRemoteActionItem.getTextClassification(), textContextMenuRemoteActionItem.getIndex());
                        i11++;
                    }
                } else if (bVar instanceof f3.f) {
                    i12++;
                }
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean d(f3.b bVar, a aVar, MenuItem menuItem) {
            ((TextContextMenuItem) bVar).d().invoke(aVar.session);
            return true;
        }

        @Override // h3.s0
        public u4.g a(ActionMode mode, View view) {
            return this.positioner.invoke();
        }

        @Override // h3.s0
        public boolean onActionItemClicked(ActionMode mode, MenuItem item) {
            return false;
        }

        @Override // h3.s0
        public boolean onCreateActionMode(ActionMode mode, Menu menu) {
            c(menu);
            return menu.size() > 0;
        }

        @Override // h3.s0
        public void onDestroyActionMode(ActionMode mode) {
            this.session.close();
        }

        @Override // h3.s0
        public boolean onPrepareActionMode(ActionMode mode, Menu menu) {
            return c(menu);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AndroidTextContextMenuToolbarProvider.android.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\t¨\u0006\u000b"}, d2 = {"Lh3/k$b;", "Lf3/g;", "<init>", "()V", "Ll30/j0;", "close", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lh70/g;", "Lh70/g;", "channel", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements f3.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final h70.g<l30.j0> channel = h70.j.b(0, null, null, 7, null);

        public final Object a(Continuation<? super l30.j0> continuation) {
            Object objH = this.channel.h(continuation);
            return objH == q30.b.f() ? objH : l30.j0.f45804a;
        }

        @Override // f3.g
        public void close() {
            this.channel.a(l30.j0.f45804a);
        }
    }

    /* JADX INFO: compiled from: AndroidTextContextMenuToolbarProvider.android.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider$showTextContextMenu$2", f = "AndroidTextContextMenuToolbarProvider.android.kt", l = {181}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f34188a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ j3.j f34190c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(j3.j jVar, Continuation<? super c> continuation) {
            super(1, continuation);
            this.f34190c = jVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void m(k kVar, s0 s0Var, b bVar) {
            ActionMode actionModeB = f1.f34151a.b(kVar.view, s0Var);
            kotlin.jvm.internal.s.e(kVar.actionMode, actionModeB);
            if (actionModeB == null) {
                bVar.close();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void n(k kVar) {
            ActionMode actionMode = kVar.actionMode;
            if (actionMode != null) {
                actionMode.finish();
            }
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Continuation<?> continuation) {
            return k.this.new c(this.f34190c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Handler handler;
            Object objF = q30.b.f();
            int i11 = this.f34188a;
            try {
                if (i11 == 0) {
                    l30.v.b(obj);
                    final b bVar = new b();
                    final s0 s0VarT = k.this.t(bVar, this.f34190c);
                    Looper looperMyLooper = Looper.myLooper();
                    Handler handler2 = k.this.view.getHandler();
                    if (looperMyLooper != (handler2 != null ? handler2.getLooper() : null)) {
                        Runnable runnable = k.this.startActionModeRunnable;
                        if (runnable == null) {
                            final k kVar = k.this;
                            Runnable runnable2 = new Runnable() { // from class: h3.l
                                @Override // java.lang.Runnable
                                public final void run() {
                                    k.c.m(kVar, s0VarT, bVar);
                                }
                            };
                            k.this.startActionModeRunnable = runnable2;
                            runnable = runnable2;
                        }
                        kotlin.coroutines.jvm.internal.b.a(k.this.view.post(runnable));
                    } else {
                        k kVar2 = k.this;
                        ActionMode actionModeB = f1.f34151a.b(kVar2.view, s0VarT);
                        if (actionModeB == null) {
                            return l30.j0.f45804a;
                        }
                        kVar2.actionMode = actionModeB;
                    }
                    this.f34188a = 1;
                    if (bVar.a(this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                if (Looper.myLooper() != (handler != null ? handler.getLooper() : null)) {
                    Runnable runnable3 = k.this.finishActionModeRunnable;
                    if (runnable3 == null) {
                        final k kVar3 = k.this;
                        Runnable runnable4 = new Runnable() { // from class: h3.m
                            @Override // java.lang.Runnable
                            public final void run() {
                                k.c.n(kVar3);
                            }
                        };
                        k.this.finishActionModeRunnable = runnable4;
                        runnable3 = runnable4;
                    }
                    kotlin.coroutines.jvm.internal.b.a(k.this.view.post(runnable3));
                } else {
                    ActionMode actionMode = k.this.actionMode;
                    if (actionMode != null) {
                        actionMode.finish();
                    }
                }
                Runnable runnable5 = k.this.startActionModeRunnable;
                if (runnable5 != null) {
                    kotlin.coroutines.jvm.internal.b.a(k.this.view.removeCallbacks(runnable5));
                }
                k.this.actionMode = null;
                return l30.j0.f45804a;
            } finally {
                k.this.snapshotStateObserver.f();
                Looper looperMyLooper2 = Looper.myLooper();
                handler = k.this.view.getHandler();
                if (looperMyLooper2 != (handler != null ? handler.getLooper() : null)) {
                    Runnable runnable6 = k.this.finishActionModeRunnable;
                    if (runnable6 == null) {
                        final k kVar4 = k.this;
                        Runnable runnable7 = new Runnable() { // from class: h3.m
                            @Override // java.lang.Runnable
                            public final void run() {
                                k.c.n(kVar4);
                            }
                        };
                        k.this.finishActionModeRunnable = runnable7;
                        runnable6 = runnable7;
                    }
                    kotlin.coroutines.jvm.internal.b.a(k.this.view.post(runnable6));
                } else {
                    ActionMode actionMode2 = k.this.actionMode;
                    if (actionMode2 != null) {
                        actionMode2.finish();
                    }
                }
                Runnable runnable8 = k.this.startActionModeRunnable;
                if (runnable8 != null) {
                    kotlin.coroutines.jvm.internal.b.a(k.this.view.removeCallbacks(runnable8));
                }
                k.this.actionMode = null;
            }
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super l30.j0> continuation) {
            return ((c) create(continuation)).invokeSuspend(l30.j0.f45804a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k(View view, z30.l<? super s0, ? extends s0> lVar, z30.a<? extends InterfaceC2371a0> aVar) {
        this.view = view;
        this.callbackInjector = lVar;
        this.coordinatesProvider = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextContextMenuData A(j3.j jVar) {
        return jVar.u0();
    }

    private final <T, S> T B(S scope, z30.l<? super S, l30.j0> onValueChanged, final z30.a<? extends T> block) {
        final kotlin.jvm.internal.n0 n0Var = new kotlin.jvm.internal.n0();
        this.snapshotStateObserver.k(scope, onValueChanged, new z30.a() { // from class: h3.i
            @Override // z30.a
            public final Object invoke() {
                return k.C(n0Var, block);
            }
        });
        T t11 = n0Var.f45123a;
        if (t11 != null) {
            return t11;
        }
        kotlin.jvm.internal.s.y("result");
        return (T) l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object] */
    public static final l30.j0 C(kotlin.jvm.internal.n0 n0Var, z30.a aVar) {
        n0Var.f45123a = aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 D(k kVar, Object obj) {
        ActionMode actionMode = kVar.actionMode;
        if (actionMode != null) {
            actionMode.invalidate();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 E(k kVar, Object obj) {
        ActionMode actionMode = kVar.actionMode;
        if (actionMode != null) {
            f1.f34151a.a(actionMode);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 F(k kVar, final z30.a aVar) {
        Handler handler = kVar.view.getHandler();
        if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
            aVar.invoke();
        } else {
            Handler handler2 = kVar.view.getHandler();
            if (handler2 != null) {
                handler2.post(new Runnable() { // from class: h3.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        k.G(aVar);
                    }
                });
            }
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(z30.a aVar) {
        aVar.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final s0 t(b session, final j3.j dataProvider) {
        s0 s0VarInvoke;
        a aVar = new a(session, new z30.a() { // from class: h3.d
            @Override // z30.a
            public final Object invoke() {
                return k.u(this.f34130a, dataProvider);
            }
        }, new z30.a() { // from class: h3.e
            @Override // z30.a
            public final Object invoke() {
                return k.v(this.f34139a, dataProvider);
            }
        }, this.view);
        z30.l<s0, s0> lVar = this.callbackInjector;
        return (lVar == null || (s0VarInvoke = lVar.invoke(aVar)) == null) ? aVar : s0VarInvoke;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextContextMenuData u(k kVar, j3.j jVar) {
        return kVar.z(jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u4.g v(k kVar, j3.j jVar) {
        return kVar.x(jVar);
    }

    private final u4.g x(final j3.j dataProvider) {
        return (u4.g) B("positioner", this.onPositionChange, new z30.a() { // from class: h3.h
            @Override // z30.a
            public final Object invoke() {
                return k.y(this.f34155a, dataProvider);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u4.g y(k kVar, j3.j jVar) {
        InterfaceC2371a0 interfaceC2371a0Invoke = kVar.coordinatesProvider.invoke();
        if (!interfaceC2371a0Invoke.d()) {
            interfaceC2371a0Invoke = null;
        }
        InterfaceC2371a0 interfaceC2371a0 = interfaceC2371a0Invoke;
        return interfaceC2371a0 == null ? u4.g.INSTANCE.a() : jVar.D1(interfaceC2371a0).r(C2375b0.h(interfaceC2371a0));
    }

    private final TextContextMenuData z(final j3.j dataProvider) {
        return (TextContextMenuData) B("dataBuilder", this.onDataChange, new z30.a() { // from class: h3.g
            @Override // z30.a
            public final Object invoke() {
                return k.A(dataProvider);
            }
        });
    }

    public final void H() {
        this.snapshotStateObserver.q();
    }

    @Override // j3.k
    public Object a(j3.j jVar, Continuation<? super l30.j0> continuation) {
        Object objE = c2.e(this.mutatorMutex, null, new c(jVar, null), continuation, 1, null);
        return objE == q30.b.f() ? objE : l30.j0.f45804a;
    }

    public final void w() {
        this.snapshotStateObserver.r();
        this.snapshotStateObserver.f();
        ActionMode actionMode = this.actionMode;
        if (actionMode != null) {
            actionMode.finish();
        }
        this.actionMode = null;
    }
}
