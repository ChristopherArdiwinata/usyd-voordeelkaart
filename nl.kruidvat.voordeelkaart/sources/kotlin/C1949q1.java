package kotlin;

import android.content.Context;
import android.os.Build;
import com.adyen.threeds2.R;
import d8.EmittableButton;
import d8.EmittableImage;
import d8.k;
import d8.t;
import d8.w;
import e8.ActionModifier;
import h8.EmittableLazyList;
import h8.EmittableLazyListItem;
import h8.EmittableLazyVerticalGridListItem;
import i8.g;
import i8.h;
import i8.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import m8.Alignment;
import m8.EmittableBox;
import m8.EmittableColumn;
import m8.EmittableRow;
import m8.EmittableSpacer;
import m8.e;
import m8.j;
import m8.q;
import q8.EmittableText;
import r8.d;
import z30.p;

/* JADX INFO: renamed from: f8.q1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: WidgetLayout.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\n\u001a\u00020\t*\u00020\u00072\u0006\u0010\u0003\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\r\u001a\u00020\t*\u00020\u00072\u0006\u0010\u0003\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u0010\u001a\u00020\t*\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001b\u0010\u0013\u001a\u00020\t*\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001b\u0010\u0016\u001a\u00020\t*\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0016\u0010\u001f\u001a\u00020\u001e*\u00020\u001dH\u0002ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 \u001a\u0016\u0010#\u001a\u00020\"*\u00020!H\u0002ø\u0001\u0000¢\u0006\u0004\b#\u0010$\u001a\u0013\u0010&\u001a\u00020%*\u00020\u0002H\u0002¢\u0006\u0004\b&\u0010'\u001a\u001b\u0010*\u001a\u00020)*\u00020(2\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b*\u0010+\"\u0018\u0010/\u001a\u00020(*\u00020,8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.\"\u0018\u00101\u001a\u00020(*\u00020,8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u0010.\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00062"}, d2 = {"Landroid/content/Context;", "context", "Ld8/k;", "element", "Li8/g;", "b", "(Landroid/content/Context;Ld8/k;)Li8/g;", "Li8/g$a;", "Ld8/n;", "Ll30/j0;", "i", "(Li8/g$a;Ld8/n;)V", "Lm8/g;", "h", "(Li8/g$a;Lm8/g;)V", "Lh8/a;", "j", "(Li8/g$a;Lh8/a;)V", "Lm8/h;", "k", "(Li8/g$a;Lm8/h;)V", "Lm8/f;", "g", "(Li8/g$a;Lm8/f;)V", "", "appWidgetId", "", "f", "(I)Ljava/lang/String;", "Lm8/a$c;", "Li8/j;", "m", "(I)Li8/j;", "Lm8/a$b;", "Li8/d;", "n", "(I)Li8/d;", "Li8/h;", "d", "(Ld8/k;)Li8/h;", "Lr8/d;", "Li8/c;", "l", "(Lr8/d;Landroid/content/Context;)Li8/c;", "Ld8/t;", "e", "(Ld8/t;)Lr8/d;", "widthModifier", "c", "heightModifier", "glance-appwidget_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1949q1 {

    /* JADX INFO: renamed from: f8.q1$a */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u00012\b\u0010\u0001\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "acc", "Ld8/t$b;", "cur", "a", "(Ljava/lang/Object;Ld8/t$b;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
    public static final class a extends u implements p<ActionModifier, t.b, ActionModifier> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f27878b = new a();

        public a() {
            super(2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ActionModifier invoke(ActionModifier actionModifier, t.b bVar) {
            return bVar instanceof ActionModifier ? bVar : actionModifier;
        }
    }

    /* JADX INFO: renamed from: f8.q1$c */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u00012\b\u0010\u0001\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "acc", "Ld8/t$b;", "cur", "a", "(Ljava/lang/Object;Ld8/t$b;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
    public static final class c extends u implements p<q, t.b, q> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f27880b = new c();

        public c() {
            super(2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final q invoke(q qVar, t.b bVar) {
            return bVar instanceof q ? bVar : qVar;
        }
    }

    /* JADX INFO: renamed from: f8.q1$d */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u00012\b\u0010\u0001\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "acc", "Ld8/t$b;", "cur", "a", "(Ljava/lang/Object;Ld8/t$b;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
    public static final class d extends u implements p<j, t.b, j> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f27881b = new d();

        public d() {
            super(2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final j invoke(j jVar, t.b bVar) {
            return bVar instanceof j ? bVar : jVar;
        }
    }

    public static final g b(Context context, k kVar) {
        g.a aVarA0 = g.a0();
        aVarA0.D(d(kVar));
        aVarA0.F(l(e(kVar.getModifier()), context));
        aVarA0.y(l(c(kVar.getModifier()), context));
        aVarA0.v(kVar.getModifier().f(null, a.f27878b) != null);
        if (kVar.getModifier().f(null, b.f27879b) != null) {
            aVarA0.B(i.BACKGROUND_NODE);
        }
        if (kVar instanceof EmittableImage) {
            i(aVarA0, (EmittableImage) kVar);
        } else if (kVar instanceof EmittableColumn) {
            h(aVarA0, (EmittableColumn) kVar);
        } else if (kVar instanceof EmittableRow) {
            k(aVarA0, (EmittableRow) kVar);
        } else if (kVar instanceof EmittableBox) {
            g(aVarA0, (EmittableBox) kVar);
        } else if (kVar instanceof h8.a) {
            j(aVarA0, (h8.a) kVar);
        }
        if ((kVar instanceof d8.p) && !(kVar instanceof EmittableLazyList)) {
            List<k> listB = ((d8.p) kVar).b();
            ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listB, 10));
            Iterator<T> it = listB.iterator();
            while (it.hasNext()) {
                arrayList.add(b(context, (k) it.next()));
            }
            aVarA0.u(arrayList);
        }
        return (g) aVarA0.build();
    }

    private static final r8.d c(t tVar) {
        r8.d dVar;
        j jVar = (j) tVar.f(null, d.f27881b);
        return (jVar == null || (dVar = jVar.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) == null) ? d.e.f64818a : dVar;
    }

    private static final h d(k kVar) {
        if (kVar instanceof EmittableBox) {
            return h.BOX;
        }
        if (kVar instanceof EmittableButton) {
            return h.BUTTON;
        }
        if (kVar instanceof EmittableRow) {
            return C1965y0.a(kVar.getModifier()) ? h.RADIO_ROW : h.ROW;
        }
        if (kVar instanceof EmittableColumn) {
            return C1965y0.a(kVar.getModifier()) ? h.RADIO_COLUMN : h.COLUMN;
        }
        if (kVar instanceof EmittableText) {
            return h.TEXT;
        }
        if (kVar instanceof EmittableLazyListItem) {
            return h.LIST_ITEM;
        }
        if (kVar instanceof h8.a) {
            return h.LAZY_COLUMN;
        }
        if (kVar instanceof C1952s) {
            return h.ANDROID_REMOTE_VIEWS;
        }
        if (kVar instanceof C1954t) {
            return h.CHECK_BOX;
        }
        if (kVar instanceof EmittableSpacer) {
            return h.SPACER;
        }
        if (kVar instanceof C1966z) {
            return h.SWITCH;
        }
        if (kVar instanceof EmittableImage) {
            return h.IMAGE;
        }
        if (kVar instanceof C1960w) {
            return h.LINEAR_PROGRESS_INDICATOR;
        }
        if (kVar instanceof C1956u) {
            return h.CIRCULAR_PROGRESS_INDICATOR;
        }
        if (kVar instanceof h8.d) {
            return h.LAZY_VERTICAL_GRID;
        }
        if (kVar instanceof EmittableLazyVerticalGridListItem) {
            return h.LIST_ITEM;
        }
        if (kVar instanceof RemoteViewsRoot) {
            return h.REMOTE_VIEWS_ROOT;
        }
        if (kVar instanceof C1962x) {
            return h.RADIO_BUTTON;
        }
        if (kVar instanceof EmittableSizeBox) {
            return h.SIZE_BOX;
        }
        throw new IllegalArgumentException("Unknown element type " + kVar.getClass().getCanonicalName());
    }

    private static final r8.d e(t tVar) {
        r8.d dVar;
        q qVar = (q) tVar.f(null, c.f27880b);
        return (qVar == null || (dVar = qVar.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) == null) ? d.e.f64818a : dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String f(int i11) {
        return "appWidgetLayout-" + i11;
    }

    private static final void g(g.a aVar, EmittableBox fVar) {
        aVar.z(n(fVar.getContentAlignment().getHorizontal()));
        aVar.E(m(fVar.getContentAlignment().getVertical()));
    }

    private static final void h(g.a aVar, EmittableColumn gVar) {
        aVar.z(n(gVar.getHorizontalAlignment()));
    }

    private static final void i(g.a aVar, EmittableImage emittableImage) {
        i8.b bVar;
        int contentScale = emittableImage.getContentScale();
        e.Companion companion = e.INSTANCE;
        if (e.g(contentScale, companion.c())) {
            bVar = i8.b.FIT;
        } else if (e.g(contentScale, companion.a())) {
            bVar = i8.b.CROP;
        } else {
            if (!e.g(contentScale, companion.b())) {
                throw new IllegalStateException(("Unknown content scale " + ((Object) e.i(emittableImage.getContentScale()))).toString());
            }
            bVar = i8.b.FILL_BOUNDS;
        }
        aVar.C(bVar);
        aVar.x(!w.d(emittableImage));
        aVar.w(emittableImage.getColorFilterParams() != null);
    }

    private static final void j(g.a aVar, h8.a aVar2) {
        aVar.z(n(aVar2.getHorizontalAlignment()));
    }

    private static final void k(g.a aVar, EmittableRow hVar) {
        aVar.E(m(hVar.getVerticalAlignment()));
    }

    private static final i8.c l(r8.d dVar, Context context) {
        if (Build.VERSION.SDK_INT >= 31) {
            return C1946p1.f27873a.a(dVar);
        }
        r8.d dVarH = C1942o0.h(dVar, context);
        if (dVarH instanceof d.a) {
            return i8.c.EXACT;
        }
        if (dVarH instanceof d.e) {
            return i8.c.WRAP;
        }
        if (dVarH instanceof d.c) {
            return i8.c.FILL;
        }
        if (dVarH instanceof d.b) {
            return i8.c.EXPAND;
        }
        throw new IllegalStateException("After resolution, no other type should be present");
    }

    private static final i8.j m(int i11) {
        Alignment.c.Companion companion = Alignment.c.INSTANCE;
        if (Alignment.c.g(i11, companion.c())) {
            return i8.j.TOP;
        }
        if (Alignment.c.g(i11, companion.b())) {
            return i8.j.CENTER_VERTICALLY;
        }
        if (Alignment.c.g(i11, companion.a())) {
            return i8.j.BOTTOM;
        }
        throw new IllegalStateException(("unknown vertical alignment " + ((Object) Alignment.c.i(i11))).toString());
    }

    private static final i8.d n(int i11) {
        Alignment.b.Companion companion = Alignment.b.INSTANCE;
        if (Alignment.b.g(i11, companion.c())) {
            return i8.d.START;
        }
        if (Alignment.b.g(i11, companion.a())) {
            return i8.d.CENTER_HORIZONTALLY;
        }
        if (Alignment.b.g(i11, companion.b())) {
            return i8.d.END;
        }
        throw new IllegalStateException(("unknown horizontal alignment " + ((Object) Alignment.b.i(i11))).toString());
    }

    /* JADX INFO: renamed from: f8.q1$b */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u00012\b\u0010\u0001\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "acc", "Ld8/t$b;", "cur", "a", "(Ljava/lang/Object;Ld8/t$b;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
    public static final class b extends u implements p<Object, t.b, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f27879b = new b();

        public b() {
            super(2);
        }

        /* JADX WARN: Incorrect return type in method signature: (Ljava/lang/Object;Ld8/t$b;)V */
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object obj, t.b bVar) {
            return obj;
        }
    }
}
