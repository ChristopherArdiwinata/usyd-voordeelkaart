package kotlin;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.app.TaskStackBuilder;
import com.adyen.threeds2.R;
import j9.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.m;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import w60.k;
import z30.l;

/* JADX INFO: renamed from: e9.g1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NavDeepLinkBuilder.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u001dB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u001b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0001\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J+\u0010\u0015\u001a\u00020\u00002\b\b\u0001\u0010\n\u001a\u00020\t2\u0010\b\u0002\u0010\u0014\u001a\n\u0018\u00010\u0012j\u0004\u0018\u0001`\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0017\u001a\u00020\u00002\b\b\u0001\u0010\n\u001a\u00020\t2\u0010\b\u0002\u0010\u0014\u001a\n\u0018\u00010\u0012j\u0004\u0018\u0001`\u0013H\u0007¢\u0006\u0004\b\u0017\u0010\u0016J\u001d\u0010\u0018\u001a\u00020\u00002\u000e\u0010\u0014\u001a\n\u0018\u00010\u0012j\u0004\u0018\u0001`\u0013¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010$\u001a\u00020\u001f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0016\u0010(\u001a\u0004\u0018\u00010%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010.R\u001a\u00103\u001a\b\u0012\u0004\u0012\u000201008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u00102R\u001e\u00105\u001a\n\u0018\u00010\u0012j\u0004\u0018\u0001`\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u00104¨\u00066"}, d2 = {"Le9/g1;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Le9/m0;", "navController", "(Le9/m0;)V", "", "destId", "Le9/j1;", "h", "(I)Le9/j1;", "Ll30/j0;", "l", "()V", "g", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "args", "j", "(ILandroid/os/Bundle;)Le9/g1;", "e", "i", "(Landroid/os/Bundle;)Le9/g1;", "Landroidx/core/app/TaskStackBuilder;", "f", "()Landroidx/core/app/TaskStackBuilder;", "a", "Landroid/content/Context;", "Lj9/h;", "b", "Lj9/h;", "getNavContext$navigation_runtime_release", "()Lj9/h;", "navContext", "Landroid/app/Activity;", "c", "Landroid/app/Activity;", "activity", "Landroid/content/Intent;", "d", "Landroid/content/Intent;", "intent", "Le9/n1;", "Le9/n1;", "graph", "", "Le9/g1$a;", "Ljava/util/List;", "destinations", "Landroid/os/Bundle;", "globalArgs", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1828g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final h navContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Activity activity;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Intent intent;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private C1856n1 graph;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final List<a> destinations;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private Bundle globalArgs;

    /* JADX INFO: renamed from: e9.g1$a */
    /* JADX INFO: compiled from: NavDeepLinkBuilder.android.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001f\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\t\u0010\u000e¨\u0006\u000f"}, d2 = {"Le9/g1$a;", "", "", "destinationId", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "arguments", "<init>", "(ILandroid/os/Bundle;)V", "a", "I", "b", "()I", "Landroid/os/Bundle;", "()Landroid/os/Bundle;", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int destinationId;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final Bundle arguments;

        public a(int i11, Bundle bundle) {
            this.destinationId = i11;
            this.arguments = bundle;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Bundle getArguments() {
            return this.arguments;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getDestinationId() {
            return this.destinationId;
        }
    }

    public C1828g1(Context context) {
        Intent launchIntentForPackage;
        s.i(context, "context");
        this.context = context;
        this.navContext = new h(context);
        Activity activity = (Activity) k.K(k.T(k.n(context, new l() { // from class: e9.e1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C1828g1.c((Context) obj);
            }
        }), new l() { // from class: e9.f1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C1828g1.d((Context) obj);
            }
        }));
        this.activity = activity;
        if (activity != null) {
            launchIntentForPackage = new Intent(context, activity.getClass());
        } else {
            launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
            if (launchIntentForPackage == null) {
                launchIntentForPackage = new Intent();
            }
        }
        launchIntentForPackage.addFlags(268468224);
        this.intent = launchIntentForPackage;
        this.destinations = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Context c(Context it) {
        s.i(it, "it");
        ContextWrapper contextWrapper = it instanceof ContextWrapper ? (ContextWrapper) it : null;
        if (contextWrapper != null) {
            return contextWrapper.getBaseContext();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Activity d(Context it) {
        s.i(it, "it");
        if (it instanceof Activity) {
            return (Activity) it;
        }
        return null;
    }

    private final void g() {
        ArrayList arrayList = new ArrayList();
        ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
        C1840j1 c1840j1 = null;
        for (a aVar : this.destinations) {
            int destinationId = aVar.getDestinationId();
            Bundle arguments = aVar.getArguments();
            C1840j1 c1840j1H = h(destinationId);
            if (c1840j1H == null) {
                throw new IllegalArgumentException("Navigation destination " + C1840j1.INSTANCE.d(this.navContext, destinationId) + " cannot be found in the navigation graph " + this.graph);
            }
            for (int i11 : c1840j1H.f(c1840j1)) {
                arrayList.add(Integer.valueOf(i11));
                arrayList2.add(arguments);
            }
            c1840j1 = c1840j1H;
        }
        this.intent.putExtra("android-support-nav:controller:deepLinkIds", u.j1(arrayList));
        this.intent.putParcelableArrayListExtra("android-support-nav:controller:deepLinkArgs", arrayList2);
    }

    private final C1840j1 h(int destId) {
        m mVar = new m();
        C1856n1 c1856n1 = this.graph;
        s.f(c1856n1);
        mVar.add(c1856n1);
        while (!mVar.isEmpty()) {
            C1840j1 c1840j1 = (C1840j1) mVar.removeFirst();
            if (c1840j1.n() == destId) {
                return c1840j1;
            }
            if (c1840j1 instanceof C1856n1) {
                Iterator<C1840j1> it = ((C1856n1) c1840j1).iterator();
                while (it.hasNext()) {
                    mVar.add(it.next());
                }
            }
        }
        return null;
    }

    public static /* synthetic */ C1828g1 k(C1828g1 c1828g1, int i11, Bundle bundle, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            bundle = null;
        }
        return c1828g1.j(i11, bundle);
    }

    private final void l() {
        Iterator<a> it = this.destinations.iterator();
        while (it.hasNext()) {
            int destinationId = it.next().getDestinationId();
            if (h(destinationId) == null) {
                throw new IllegalArgumentException("Navigation destination " + C1840j1.INSTANCE.d(this.navContext, destinationId) + " cannot be found in the navigation graph " + this.graph);
            }
        }
    }

    public final C1828g1 e(int destId, Bundle args) {
        this.destinations.add(new a(destId, args));
        if (this.graph != null) {
            l();
        }
        return this;
    }

    public final TaskStackBuilder f() {
        if (this.graph == null) {
            throw new IllegalStateException("You must call setGraph() before constructing the deep link");
        }
        if (this.destinations.isEmpty()) {
            throw new IllegalStateException("You must call setDestination() or addDestination() before constructing the deep link");
        }
        g();
        TaskStackBuilder taskStackBuilderB = TaskStackBuilder.f(this.context).b(new Intent(this.intent));
        s.h(taskStackBuilderB, "addNextIntentWithParentStack(...)");
        int iH = taskStackBuilderB.h();
        for (int i11 = 0; i11 < iH; i11++) {
            Intent intentG = taskStackBuilderB.g(i11);
            if (intentG != null) {
                intentG.putExtra("android-support-nav:controller:deepLinkIntent", this.intent);
            }
        }
        return taskStackBuilderB;
    }

    public final C1828g1 i(Bundle args) {
        this.globalArgs = args;
        this.intent.putExtra("android-support-nav:controller:deepLinkExtras", args);
        return this;
    }

    public final C1828g1 j(int destId, Bundle args) {
        this.destinations.clear();
        this.destinations.add(new a(destId, args));
        if (this.graph != null) {
            l();
        }
        return this;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1828g1(C1851m0 navController) {
        this(navController.getContext());
        s.i(navController, "navController");
        this.graph = navController.w();
    }
}
