package jx;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.ViewCompat;
import com.adyen.threeds2.R;
import ex.b;
import f70.b2;
import f70.k;
import f70.o0;
import h70.x;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC2286h;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.a1;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import l30.v;
import z30.p;
import z30.q;

/* JADX INFO: compiled from: ClusterRenderer.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0007\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0003ABCBy\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012 \u0010\u0012\u001a\u001c\u0012\u0018\u0012\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000f0\f\u0012\u001a\u0010\u0013\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000f0\f¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00170\u0016*\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ&\u0010 \u001a\u00020\u00112\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u00172\u0006\u0010\u001f\u001a\u00020\u001eH\u0082@¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020#2\u0006\u0010\u001f\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J#\u0010'\u001a\u00020\u00112\u0012\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00100\u0016H\u0016¢\u0006\u0004\b'\u0010(J\u001d\u0010*\u001a\u00020#2\f\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0014¢\u0006\u0004\b*\u0010+J\u001f\u0010/\u001a\u00020\u00112\u0006\u0010,\u001a\u00028\u00002\u0006\u0010.\u001a\u00020-H\u0014¢\u0006\u0004\b/\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R.\u0010\u0012\u001a\u001c\u0012\u0018\u0012\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000f0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00106R(\u0010\u0013\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000f0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00106R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R&\u0010@\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0017\u0012\u0004\u0012\u00020\u001b0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006D"}, d2 = {"Ljx/c;", "Lex/b;", "T", "Lgx/f;", "Landroid/content/Context;", "context", "Lf70/o0;", "scope", "Lir/c;", "map", "Lex/c;", "clusterManager", "Lz3/t5;", "Lix/h;", "viewRendererState", "Lkotlin/Function1;", "Lex/a;", "Ll30/j0;", "clusterContentState", "clusterItemContentState", "<init>", "(Landroid/content/Context;Lf70/o0;Lir/c;Lex/c;Lz3/t5;Lz3/t5;Lz3/t5;)V", "", "Ljx/c$c;", "e0", "(Lex/a;)Ljava/util/Set;", "key", "Ljx/c$b;", "f0", "(Ljx/c$c;)Ljx/c$b;", "Ljx/c$a;", "view", "d0", "(Ljx/c$c;Ljx/c$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/platform/a;", "Lkr/b;", "g0", "(Landroidx/compose/ui/platform/a;)Lkr/b;", "clusters", "h", "(Ljava/util/Set;)V", "cluster", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "(Lex/a;)Lkr/b;", "item", "Lkr/i;", "markerOptions", "R", "(Lex/b;Lkr/i;)V", "v", "Landroid/content/Context;", "w", "Lf70/o0;", "x", "Lz3/t5;", "y", "z", "Landroid/graphics/Canvas;", "A", "Landroid/graphics/Canvas;", "fakeCanvas", "", "B", "Ljava/util/Map;", "keysToViews", "a", "b", "c", "maps-compose-utils_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c<T extends ex.b> extends gx.f<T> {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final Canvas fakeCanvas;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final Map<AbstractC0608c<T>, b> keysToViews;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final o0 scope;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3928t5<InterfaceC2286h> viewRendererState;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3928t5<q<ex.a<T>, InterfaceC3901q, Integer, j0>> clusterContentState;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3928t5<q<T, InterfaceC3901q, Integer, j0>> clusterItemContentState;

    /* JADX INFO: compiled from: ClusterRenderer.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R*\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Ljx/c$a;", "Landroidx/compose/ui/platform/a;", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "Ll30/j0;", "content", "<init>", "(Landroid/content/Context;Lz30/p;)V", "a", "(Lz3/q;I)V", "Landroid/view/View;", "child", "target", "onDescendantInvalidated", "(Landroid/view/View;Landroid/view/View;)V", "i", "Lz30/p;", "j", "Lz30/a;", "getOnInvalidate", "()Lz30/a;", "setOnInvalidate", "(Lz30/a;)V", "onInvalidate", "maps-compose-utils_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a extends androidx.compose.ui.platform.a {

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private final p<InterfaceC3901q, Integer, j0> content;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        private z30.a<j0> onInvalidate;

        /* JADX INFO: renamed from: jx.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ClusterRenderer.kt */
        @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C0607a extends u implements p<InterfaceC3901q, Integer, j0> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f42823c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0607a(int i11) {
                super(2);
                this.f42823c = i11;
            }

            public final void a(InterfaceC3901q interfaceC3901q, int i11) {
                a.this.a(interfaceC3901q, C3905q3.a(this.f42823c | 1));
            }

            @Override // z30.p
            public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
                a(interfaceC3901q, num.intValue());
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Context context, p<? super InterfaceC3901q, ? super Integer, j0> content) {
            super(context, null, 0, 6, null);
            s.i(context, "context");
            s.i(content, "content");
            this.content = content;
        }

        @Override // androidx.compose.ui.platform.a
        public void a(InterfaceC3901q interfaceC3901q, int i11) {
            InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(77023790);
            if (C3804c0.m()) {
                C3804c0.q(77023790, i11, -1, "com.google.maps.android.compose.clustering.ComposeUiClusterRenderer.InvalidatingComposeView.Content (ClusterRenderer.kt:219)");
            }
            this.content.invoke(interfaceC3901qJ, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
            if (interfaceC3878m4M != null) {
                interfaceC3878m4M.a(new C0607a(i11));
            }
        }

        @Override // android.view.ViewGroup, android.view.ViewParent
        public void onDescendantInvalidated(View child, View target) {
            s.i(child, "child");
            s.i(target, "target");
            super.onDescendantInvalidated(child, target);
            z30.a<j0> aVar = this.onInvalidate;
            if (aVar != null) {
                aVar.invoke();
            }
        }

        public final void setOnInvalidate(z30.a<j0> aVar) {
            this.onInvalidate = aVar;
        }
    }

    /* JADX INFO: compiled from: ClusterRenderer.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\t\u0010\u000e¨\u0006\u000f"}, d2 = {"Ljx/c$b;", "", "Landroidx/compose/ui/platform/a;", "view", "Lkotlin/Function0;", "Ll30/j0;", "onRemove", "<init>", "(Landroidx/compose/ui/platform/a;Lz30/a;)V", "a", "Landroidx/compose/ui/platform/a;", "b", "()Landroidx/compose/ui/platform/a;", "Lz30/a;", "()Lz30/a;", "maps-compose-utils_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final androidx.compose.ui.platform.a view;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final z30.a<j0> onRemove;

        public b(androidx.compose.ui.platform.a view, z30.a<j0> onRemove) {
            s.i(view, "view");
            s.i(onRemove, "onRemove");
            this.view = view;
            this.onRemove = onRemove;
        }

        public final z30.a<j0> a() {
            return this.onRemove;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final androidx.compose.ui.platform.a getView() {
            return this.view;
        }
    }

    /* JADX INFO: renamed from: jx.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ClusterRenderer.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\u00020\u0003:\u0002\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\b\t¨\u0006\n"}, d2 = {"Ljx/c$c;", "Lex/b;", "T", "", "<init>", "()V", "a", "b", "Ljx/c$c$a;", "Ljx/c$c$b;", "maps-compose-utils_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static abstract class AbstractC0608c<T extends ex.b> {

        /* JADX INFO: renamed from: jx.c$c$a, reason: from toString */
        /* JADX INFO: compiled from: ClusterRenderer.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00020\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, d2 = {"Ljx/c$c$a;", "Lex/b;", "T", "Ljx/c$c;", "Lex/a;", "cluster", "<init>", "(Lex/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lex/a;", "()Lex/a;", "maps-compose-utils_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* data */ class Cluster<T extends ex.b> extends AbstractC0608c<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
            private final ex.a<T> cluster;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Cluster(ex.a<T> cluster) {
                super(null);
                s.i(cluster, "cluster");
                this.cluster = cluster;
            }

            public final ex.a<T> a() {
                return this.cluster;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Cluster) && s.e(this.cluster, ((Cluster) other).cluster);
            }

            public int hashCode() {
                return this.cluster.hashCode();
            }

            public String toString() {
                return "Cluster(cluster=" + this.cluster + ')';
            }
        }

        /* JADX INFO: renamed from: jx.c$c$b, reason: from toString */
        /* JADX INFO: compiled from: ClusterRenderer.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00020\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00028\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00028\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Ljx/c$c$b;", "Lex/b;", "T", "Ljx/c$c;", "item", "<init>", "(Lex/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lex/b;", "()Lex/b;", "maps-compose-utils_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* data */ class Item<T extends ex.b> extends AbstractC0608c<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
            private final T item;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Item(T item) {
                super(null);
                s.i(item, "item");
                this.item = item;
            }

            public final T a() {
                return this.item;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Item) && s.e(this.item, ((Item) other).item);
            }

            public int hashCode() {
                return this.item.hashCode();
            }

            public String toString() {
                return "Item(item=" + this.item + ')';
            }
        }

        public /* synthetic */ AbstractC0608c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private AbstractC0608c() {
        }
    }

    /* JADX INFO: compiled from: ClusterRenderer.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.google.maps.android.compose.clustering.ComposeUiClusterRenderer$collectInvalidationsAndRerender$3", f = "ClusterRenderer.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lex/b;", "T", "Ll30/j0;", "it", "<anonymous>", "(V)V"}, k = 3, mv = {1, 9, 0})
    static final class e extends m implements p<j0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f42841a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AbstractC0608c<T> f42842b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ c<T> f42843c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ a f42844d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(AbstractC0608c<T> abstractC0608c, c<T> cVar, a aVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f42842b = abstractC0608c;
            this.f42843c = cVar;
            this.f42844d = aVar;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(j0 j0Var, Continuation<? super j0> continuation) {
            return ((e) create(j0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new e(this.f42842b, this.f42843c, this.f42844d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            kr.h hVarN;
            q30.b.f();
            if (this.f42841a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            AbstractC0608c<T> abstractC0608c = this.f42842b;
            if (abstractC0608c instanceof AbstractC0608c.Cluster) {
                hVarN = this.f42843c.M(((AbstractC0608c.Cluster) abstractC0608c).a());
            } else {
                if (!(abstractC0608c instanceof AbstractC0608c.Item)) {
                    throw new NoWhenBranchMatchedException();
                }
                hVarN = this.f42843c.N(((AbstractC0608c.Item) abstractC0608c).a());
            }
            if (hVarN != null) {
                hVarN.j(this.f42843c.g0(this.f42844d));
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ClusterRenderer.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.google.maps.android.compose.clustering.ComposeUiClusterRenderer$createAndAddView$rerenderJob$1", f = "ClusterRenderer.kt", l = {101}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lex/b;", "T", "Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class f extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f42845a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c<T> f42846b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AbstractC0608c<T> f42847c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ a f42848d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(c<T> cVar, AbstractC0608c<T> abstractC0608c, a aVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f42846b = cVar;
            this.f42847c = abstractC0608c;
            this.f42848d = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new f(this.f42846b, this.f42847c, this.f42848d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f42845a;
            if (i11 == 0) {
                v.b(obj);
                c<T> cVar = this.f42846b;
                AbstractC0608c<T> abstractC0608c = this.f42847c;
                a aVar = this.f42848d;
                this.f42845a = 1;
                if (cVar.d0(abstractC0608c, aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ClusterRenderer.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lex/b;", "T", "Ll30/j0;", "a", "(Lz3/q;I)V"}, k = 3, mv = {1, 9, 0})
    static final class g extends u implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c<T> f42849b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AbstractC0608c<T> f42850c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(c<T> cVar, AbstractC0608c<T> abstractC0608c) {
            super(2);
            this.f42849b = cVar;
            this.f42850c = abstractC0608c;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if ((i11 & 11) == 2 && interfaceC3901q.k()) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-231222560, i11, -1, "com.google.maps.android.compose.clustering.ComposeUiClusterRenderer.createAndAddView.<anonymous> (ClusterRenderer.kt:90)");
            }
            q qVar = (q) ((c) this.f42849b).clusterContentState.getValue();
            if (qVar != null) {
                qVar.invoke(((AbstractC0608c.Cluster) this.f42850c).a(), interfaceC3901q, 8);
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ClusterRenderer.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lex/b;", "T", "Ll30/j0;", "a", "(Lz3/q;I)V"}, k = 3, mv = {1, 9, 0})
    static final class h extends u implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c<T> f42851b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AbstractC0608c<T> f42852c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(c<T> cVar, AbstractC0608c<T> abstractC0608c) {
            super(2);
            this.f42851b = cVar;
            this.f42852c = abstractC0608c;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if ((i11 & 11) == 2 && interfaceC3901q.k()) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-1883693097, i11, -1, "com.google.maps.android.compose.clustering.ComposeUiClusterRenderer.createAndAddView.<anonymous> (ClusterRenderer.kt:94)");
            }
            q qVar = (q) ((c) this.f42851b).clusterItemContentState.getValue();
            if (qVar != null) {
                qVar.invoke(((AbstractC0608c.Item) this.f42852c).a(), interfaceC3901q, 0);
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ClusterRenderer.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lex/b;", "T", "Ll30/j0;", "a", "()V"}, k = 3, mv = {1, 9, 0})
    static final class i extends u implements z30.a<j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b2 f42853b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC2286h.a f42854c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(b2 b2Var, InterfaceC2286h.a aVar) {
            super(0);
            this.f42853b = b2Var;
            this.f42854c = aVar;
        }

        public final void a() {
            b2.a.a(this.f42853b, null, 1, null);
            this.f42854c.d();
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public c(Context context, o0 scope, ir.c map, ex.c<T> clusterManager, InterfaceC3928t5<? extends InterfaceC2286h> viewRendererState, InterfaceC3928t5<? extends q<? super ex.a<T>, ? super InterfaceC3901q, ? super Integer, j0>> clusterContentState, InterfaceC3928t5<? extends q<? super T, ? super InterfaceC3901q, ? super Integer, j0>> clusterItemContentState) {
        super(context, map, clusterManager);
        s.i(context, "context");
        s.i(scope, "scope");
        s.i(map, "map");
        s.i(clusterManager, "clusterManager");
        s.i(viewRendererState, "viewRendererState");
        s.i(clusterContentState, "clusterContentState");
        s.i(clusterItemContentState, "clusterItemContentState");
        this.context = context;
        this.scope = scope;
        this.viewRendererState = viewRendererState;
        this.clusterContentState = clusterContentState;
        this.clusterItemContentState = clusterItemContentState;
        this.fakeCanvas = new Canvas();
        this.keysToViews = new LinkedHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object d0(AbstractC0608c<T> abstractC0608c, a aVar, Continuation<? super j0> continuation) {
        Object objJ = i70.i.j(i70.i.e(new d(aVar, null)), new e(abstractC0608c, this, aVar, null), continuation);
        return objJ == q30.b.f() ? objJ : j0.f45804a;
    }

    private final Set<AbstractC0608c<T>> e0(ex.a<T> aVar) {
        if (Y(aVar)) {
            return a1.c(new AbstractC0608c.Cluster(aVar));
        }
        Collection<T> collectionB = aVar.b();
        s.h(collectionB, "getItems(...)");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (T t11 : collectionB) {
            s.f(t11);
            linkedHashSet.add(new AbstractC0608c.Item(t11));
        }
        return linkedHashSet;
    }

    private final b f0(AbstractC0608c<T> key) {
        h4.f fVarC;
        Context context = this.context;
        if (key instanceof AbstractC0608c.Cluster) {
            fVarC = h4.m.c(-231222560, true, new g(this, key));
        } else {
            if (!(key instanceof AbstractC0608c.Item)) {
                throw new NoWhenBranchMatchedException();
            }
            fVarC = h4.m.c(-1883693097, true, new h(this, key));
        }
        a aVar = new a(context, fVarC);
        b bVar = new b(aVar, new i(k.d(this.scope, null, null, new f(this, key, aVar, null), 3, null), this.viewRendererState.getValue().a(aVar)));
        this.keysToViews.put(key, bVar);
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final kr.b g0(androidx.compose.ui.platform.a view) {
        view.draw(this.fakeCanvas);
        ViewParent parent = view.getParent();
        s.g(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) parent;
        view.measure(View.MeasureSpec.makeMeasureSpec(viewGroup.getWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(viewGroup.getHeight(), Integer.MIN_VALUE));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        Integer numValueOf = Integer.valueOf(view.getMeasuredWidth());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 1;
        Integer numValueOf2 = Integer.valueOf(view.getMeasuredHeight());
        Integer num = numValueOf2.intValue() > 0 ? numValueOf2 : null;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iIntValue, num != null ? num.intValue() : 1, Bitmap.Config.ARGB_8888);
        s.h(bitmapCreateBitmap, "createBitmap(...)");
        view.draw(new Canvas(bitmapCreateBitmap));
        kr.b bVarA = kr.c.a(bitmapCreateBitmap);
        s.h(bVarA, "fromBitmap(...)");
        return bVarA;
    }

    @Override // gx.f
    protected kr.b L(ex.a<T> cluster) {
        Object obj;
        b bVarF0;
        s.i(cluster, "cluster");
        if (this.clusterContentState.getValue() == null) {
            kr.b bVarL = super.L(cluster);
            s.f(bVarL);
            return bVarL;
        }
        Iterator<T> it = this.keysToViews.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            AbstractC0608c abstractC0608c = (AbstractC0608c) ((Map.Entry) next).getKey();
            AbstractC0608c.Cluster cluster2 = abstractC0608c instanceof AbstractC0608c.Cluster ? (AbstractC0608c.Cluster) abstractC0608c : null;
            if (s.e(cluster2 != null ? cluster2.a() : null, cluster)) {
                obj = next;
                break;
            }
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry == null || (bVarF0 = (b) entry.getValue()) == null) {
            bVarF0 = f0((AbstractC0608c) kotlin.collections.u.r0(e0(cluster)));
        }
        return g0(bVarF0.getView());
    }

    @Override // gx.f
    protected void R(T item, kr.i markerOptions) {
        Object obj;
        b bVarF0;
        s.i(item, "item");
        s.i(markerOptions, "markerOptions");
        super.R(item, markerOptions);
        if (this.clusterItemContentState.getValue() != null) {
            Iterator<T> it = this.keysToViews.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                AbstractC0608c abstractC0608c = (AbstractC0608c) ((Map.Entry) next).getKey();
                AbstractC0608c.Item item2 = abstractC0608c instanceof AbstractC0608c.Item ? (AbstractC0608c.Item) abstractC0608c : null;
                if (s.e(item2 != null ? item2.a() : null, item)) {
                    obj = next;
                    break;
                }
            }
            Map.Entry entry = (Map.Entry) obj;
            if (entry == null || (bVarF0 = (b) entry.getValue()) == null) {
                bVarF0 = f0(new AbstractC0608c.Item(item));
            }
            markerOptions.Y(g0(bVarF0.getView()));
        }
    }

    @Override // gx.f, gx.a
    public void h(Set<? extends ex.a<T>> clusters) {
        s.i(clusters, "clusters");
        super.h(clusters);
        ArrayList<AbstractC0608c<T>> arrayList = new ArrayList();
        Iterator<T> it = clusters.iterator();
        while (it.hasNext()) {
            kotlin.collections.u.D(arrayList, e0((ex.a) it.next()));
        }
        Iterator<Map.Entry<AbstractC0608c<T>, b>> it2 = this.keysToViews.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry<AbstractC0608c<T>, b> next = it2.next();
            AbstractC0608c<T> key = next.getKey();
            b value = next.getValue();
            if (!arrayList.contains(key)) {
                it2.remove();
                value.a().invoke();
            }
        }
        for (AbstractC0608c<T> abstractC0608c : arrayList) {
            if (!this.keysToViews.keySet().contains(abstractC0608c)) {
                f0(abstractC0608c);
            }
        }
    }

    /* JADX INFO: compiled from: ClusterRenderer.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.google.maps.android.compose.clustering.ComposeUiClusterRenderer$collectInvalidationsAndRerender$2", f = "ClusterRenderer.kt", l = {136}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lex/b;", "T", "Lh70/u;", "Ll30/j0;", "<anonymous>", "(Lh70/u;)V"}, k = 3, mv = {1, 9, 0})
    static final class d extends m implements p<h70.u<? super j0>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f42828a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f42829b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f42830c;

        /* JADX INFO: compiled from: ClusterRenderer.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lex/b;", "T", "Ll30/j0;", "a", "()V"}, k = 3, mv = {1, 9, 0})
        static final class a extends u implements z30.a<j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ kotlin.jvm.internal.j0 f42831b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ h70.u<j0> f42832c;

            /* JADX INFO: renamed from: jx.c$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ClusterRenderer.kt */
            @kotlin.coroutines.jvm.internal.f(c = "com.google.maps.android.compose.clustering.ComposeUiClusterRenderer$collectInvalidationsAndRerender$2$1$1", f = "ClusterRenderer.kt", l = {R.styleable.AppCompatTheme_windowNoTitle}, m = "invokeSuspend")
            @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lex/b;", "T", "Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
            static final class C0609a extends m implements p<o0, Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f42833a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ h70.u<j0> f42834b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ kotlin.jvm.internal.j0 f42835c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0609a(h70.u<? super j0> uVar, kotlin.jvm.internal.j0 j0Var, Continuation<? super C0609a> continuation) {
                    super(2, continuation);
                    this.f42834b = uVar;
                    this.f42835c = j0Var;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    return new C0609a(this.f42834b, this.f42835c, continuation);
                }

                @Override // z30.p
                public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                    return ((C0609a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    Object objF = q30.b.f();
                    int i11 = this.f42833a;
                    if (i11 == 0) {
                        v.b(obj);
                        this.f42833a = 1;
                        if (g70.g.e(this) == objF) {
                            return objF;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        v.b(obj);
                    }
                    h70.u<j0> uVar = this.f42834b;
                    j0 j0Var = j0.f45804a;
                    uVar.a(j0Var);
                    this.f42835c.f45117a = false;
                    return j0Var;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(kotlin.jvm.internal.j0 j0Var, h70.u<? super j0> uVar) {
                super(0);
                this.f42831b = j0Var;
                this.f42832c = uVar;
            }

            public final void a() {
                kotlin.jvm.internal.j0 j0Var = this.f42831b;
                if (j0Var.f45117a) {
                    return;
                }
                h70.u<j0> uVar = this.f42832c;
                k.d(uVar, null, null, new C0609a(uVar, j0Var, null), 3, null);
                this.f42831b.f45117a = true;
            }

            @Override // z30.a
            public /* bridge */ /* synthetic */ j0 invoke() {
                a();
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(a aVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f42830c = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f42830c, continuation);
            dVar.f42829b = obj;
            return dVar;
        }

        @Override // z30.p
        public final Object invoke(h70.u<? super j0> uVar, Continuation<? super j0> continuation) {
            return ((d) create(uVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f42828a;
            if (i11 == 0) {
                v.b(obj);
                h70.u uVar = (h70.u) this.f42829b;
                this.f42830c.setOnInvalidate(new a(new kotlin.jvm.internal.j0(), uVar));
                a aVar = this.f42830c;
                if (!ViewCompat.O(aVar)) {
                    aVar.addOnAttachStateChangeListener(new b(aVar, aVar, uVar));
                } else if (ViewCompat.O(aVar)) {
                    aVar.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0610c(aVar, uVar));
                } else {
                    x.a.a(uVar, null, 1, null);
                }
                this.f42828a = 1;
                if (h70.s.c(uVar, null, this, 1, null) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }

        /* JADX INFO: compiled from: View.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"jx/c$d$b", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "view", "Ll30/j0;", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "core-ktx_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class b implements View.OnAttachStateChangeListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f42836a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a f42837b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ h70.u f42838c;

            public b(View view, a aVar, h70.u uVar) {
                this.f42836a = view;
                this.f42837b = aVar;
                this.f42838c = uVar;
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                this.f42836a.removeOnAttachStateChangeListener(this);
                a aVar = this.f42837b;
                if (ViewCompat.O(aVar)) {
                    aVar.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0610c(aVar, this.f42838c));
                } else {
                    x.a.a(this.f42838c, null, 1, null);
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
            }
        }

        /* JADX INFO: renamed from: jx.c$d$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: View.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"jx/c$d$c", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "view", "Ll30/j0;", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "core-ktx_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class ViewOnAttachStateChangeListenerC0610c implements View.OnAttachStateChangeListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f42839a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h70.u f42840b;

            public ViewOnAttachStateChangeListenerC0610c(View view, h70.u uVar) {
                this.f42839a = view;
                this.f42840b = uVar;
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                this.f42839a.removeOnAttachStateChangeListener(this);
                x.a.a(this.f42840b, null, 1, null);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
            }
        }
    }
}
