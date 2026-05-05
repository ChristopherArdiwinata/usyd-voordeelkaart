package u5;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import v4.e4;
import x5.z3;

/* JADX INFO: compiled from: SemanticsProperties.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\nR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\u0010\u0010\nR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0013\u0010\nR\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\b\u001a\u0004\b\u0017\u0010\nR\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\b\u001a\u0004\b\u001b\u0010\nR\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\b\u001a\u0004\b\u0007\u0010\nR\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\b \u0010\b\u001a\u0004\b!\u0010\nR\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\b\u001a\u0004\b\u0016\u0010\nR\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020%0\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\b\u001a\u0004\b&\u0010\nR\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020(0\u00048\u0006¢\u0006\f\n\u0004\b)\u0010\b\u001a\u0004\b#\u0010\nR&\u0010.\u001a\b\u0012\u0004\u0012\u00020(0\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010\b\u0012\u0004\b-\u0010\u0003\u001a\u0004\b,\u0010\nR\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020(0\u00048\u0006¢\u0006\f\n\u0004\b/\u0010\b\u001a\u0004\b0\u0010\nR\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020(0\u00048\u0006¢\u0006\f\n\u0004\b2\u0010\b\u001a\u0004\b3\u0010\nR&\u00108\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b5\u0010\b\u0012\u0004\b7\u0010\u0003\u001a\u0004\b6\u0010\nR\u001d\u00109\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\b6\u0010\b\u001a\u0004\b)\u0010\nR\u001d\u0010;\u001a\b\u0012\u0004\u0012\u00020:0\u00048\u0006¢\u0006\f\n\u0004\b,\u0010\b\u001a\u0004\b\u0012\u0010\nR\u001d\u0010>\u001a\b\u0012\u0004\u0012\u00020<0\u00048\u0006¢\u0006\f\n\u0004\b=\u0010\b\u001a\u0004\b\f\u0010\nR\u001d\u0010A\u001a\b\u0012\u0004\u0012\u00020?0\u00048\u0006¢\u0006\f\n\u0004\b@\u0010\b\u001a\u0004\b \u0010\nR\u001d\u0010E\u001a\b\u0012\u0004\u0012\u00020B0\u00048\u0006¢\u0006\f\n\u0004\bC\u0010\b\u001a\u0004\bD\u0010\nR\u001d\u0010G\u001a\b\u0012\u0004\u0012\u00020F0\u00048\u0006¢\u0006\f\n\u0004\b3\u0010\b\u001a\u0004\b+\u0010\nR\u001d\u0010J\u001a\b\u0012\u0004\u0012\u00020F0\u00048\u0006¢\u0006\f\n\u0004\bH\u0010\b\u001a\u0004\bI\u0010\nR\u001d\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\b0\u0010\b\u001a\u0004\bC\u0010\nR\u001d\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\bL\u0010\b\u001a\u0004\b=\u0010\nR\u001d\u0010P\u001a\b\u0012\u0004\u0012\u00020N0\u00048\u0006¢\u0006\f\n\u0004\b&\u0010\b\u001a\u0004\bO\u0010\nR\u001d\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\bQ\u0010\b\u001a\u0004\bR\u0010\nR\u001d\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\b\u001a\u0004\bL\u0010\nR#\u0010X\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020U0\u00050\u00048\u0006¢\u0006\f\n\u0004\bV\u0010\b\u001a\u0004\bW\u0010\nR\u001d\u0010Z\u001a\b\u0012\u0004\u0012\u00020U0\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\b\u001a\u0004\bY\u0010\nR\u001d\u0010[\u001a\b\u0012\u0004\u0012\u00020(0\u00048\u0006¢\u0006\f\n\u0004\bO\u0010\b\u001a\u0004\bH\u0010\nR\u001d\u0010\\\u001a\b\u0012\u0004\u0012\u00020U0\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\b\u001a\u0004\b5\u0010\nR\u001d\u0010^\u001a\b\u0012\u0004\u0012\u00020U0\u00048\u0006¢\u0006\f\n\u0004\b]\u0010\b\u001a\u0004\b\u001a\u0010\nR\u001d\u0010b\u001a\b\u0012\u0004\u0012\u00020_0\u00048\u0006¢\u0006\f\n\u0004\b`\u0010\b\u001a\u0004\ba\u0010\nR\u001d\u0010d\u001a\b\u0012\u0004\u0012\u00020c0\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b/\u0010\nR\u001d\u0010e\u001a\b\u0012\u0004\u0012\u00020(0\u00048\u0006¢\u0006\f\n\u0004\bR\u0010\b\u001a\u0004\b]\u0010\nR\u001d\u0010h\u001a\b\u0012\u0004\u0012\u00020f0\u00048\u0006¢\u0006\f\n\u0004\bW\u0010\b\u001a\u0004\bg\u0010\nR\u001d\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\ba\u0010\b\u001a\u0004\bV\u0010\nR\u001d\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\bY\u0010\b\u001a\u0004\b\u001e\u0010\nR)\u0010m\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020l0k0\u00048\u0006¢\u0006\f\n\u0004\bg\u0010\b\u001a\u0004\b2\u0010\nR\u001d\u0010n\u001a\b\u0012\u0004\u0012\u00020(0\u00048\u0006¢\u0006\f\n\u0004\bD\u0010\b\u001a\u0004\b@\u0010\nR\u001d\u0010o\u001a\b\u0012\u0004\u0012\u00020l0\u00048\u0006¢\u0006\f\n\u0004\bI\u0010\b\u001a\u0004\bQ\u0010\nR\u001d\u0010r\u001a\b\u0012\u0004\u0012\u00020p0\u00048\u0006¢\u0006\f\n\u0004\bq\u0010\b\u001a\u0004\b`\u0010\n¨\u0006s"}, d2 = {"Lu5/d0;", "", "<init>", "()V", "Lu5/h0;", "", "", "b", "Lu5/h0;", "d", "()Lu5/h0;", "ContentDescription", "c", "I", "StateDescription", "Lu5/k;", m20.a.f49006c, "ProgressBarRangeInfo", "e", "B", "PaneTitle", "Ll30/j0;", "f", "F", "SelectableGroup", "Lu5/d;", "g", "a", "CollectionInfo", "Lu5/e;", "h", "CollectionItemInfo", "i", "k", "Heading", "j", "Disabled", "Lu5/i;", "z", "LiveRegion", "", "l", "Focused", "m", "r", "getIsContainer$annotations", "IsContainer", "n", "x", "IsTraversalGroup", "o", "v", "IsSensitiveData", "p", "q", "getInvisibleToUser$annotations", "InvisibleToUser", "HideFromAccessibility", "Lp4/x;", "ContentType", "Lp4/v;", "s", "ContentDataType", "Lp4/z;", "t", "FillableData", "", "u", "O", "TraversalIndex", "Lu5/n;", "HorizontalScrollAxisRange", "w", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "VerticalScrollAxisRange", "IsPopup", "y", "IsDialog", "Lu5/l;", "E", "Role", "A", "J", "TestTag", "LinkTestMarker", "Lx5/e;", "C", "K", "Text", "M", "TextSubstitution", "IsShowingTextSubstitution", "InputText", "G", "EditableText", "Lx5/z3;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "TextSelectionRange", "Lc6/t;", "ImeAction", "Selected", "Lw5/a;", "N", "ToggleableState", "Password", "Error", "Lkotlin/Function1;", "", "IndexForKey", "IsEditable", "MaxTextLength", "Lv4/e4;", "Q", "Shape", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d0 f75112a = new d0();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final h0<List<String>> ContentDescription = new h0<>("ContentDescription", true, b.f75139b, null, 8, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final h0<String> StateDescription = new h0<>("StateDescription", true);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final h0<ProgressBarRangeInfo> ProgressBarRangeInfo = new h0<>("ProgressBarRangeInfo", true);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final h0<String> PaneTitle = new h0<>("PaneTitle", true, j.f75147b, null, 8, null);

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final h0<l30.j0> SelectableGroup = new h0<>("SelectableGroup", true);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static final h0<CollectionInfo> CollectionInfo = new h0<>("CollectionInfo", true);

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static final h0<u5.e> CollectionItemInfo = new h0<>("CollectionItemInfo", true);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private static final h0<l30.j0> Heading = new h0<>("Heading", true);

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private static final h0<l30.j0> Disabled = new h0<>("Disabled", true);

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private static final h0<u5.i> LiveRegion = new h0<>("LiveRegion", true);

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private static final h0<Boolean> Focused = new h0<>("Focused", true);

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private static final h0<Boolean> IsContainer = new h0<>("IsContainer", true);

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private static final h0<Boolean> IsTraversalGroup = new h0<>("IsTraversalGroup", (z30.p) null, 2, (DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private static final h0<Boolean> IsSensitiveData = new h0<>("IsSensitiveData", (z30.p) null, 2, (DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private static final h0<l30.j0> InvisibleToUser = new h0<>("InvisibleToUser", f.f75143b);

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private static final h0<l30.j0> HideFromAccessibility = new h0<>("HideFromAccessibility", e.f75142b);

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private static final h0<p4.x> ContentType = new h0<>("ContentType", c.f75140b);

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private static final h0<p4.v> ContentDataType = new h0<>("ContentDataType", a.f75138b);

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private static final h0<p4.z> FillableData = new h0<>("FillableData", d.f75141b);

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private static final h0<Float> TraversalIndex = new h0<>("TraversalIndex", o.f75152b);

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private static final h0<ScrollAxisRange> HorizontalScrollAxisRange = new h0<>("HorizontalScrollAxisRange", true);

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private static final h0<ScrollAxisRange> VerticalScrollAxisRange = new h0<>("VerticalScrollAxisRange", true);

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private static final h0<l30.j0> IsPopup = new h0<>("IsPopup", true, h.f75145b, null, 8, null);

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private static final h0<l30.j0> IsDialog = new h0<>("IsDialog", true, g.f75144b, null, 8, null);

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private static final h0<u5.l> Role = new h0<>("Role", true, k.f75148b, null, 8, null);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private static final h0<String> TestTag = new h0<>("TestTag", false, m.f75150b, null, 8, null);

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private static final h0<l30.j0> LinkTestMarker = new h0<>("LinkTestMarker", false, i.f75146b, null, 8, null);

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private static final h0<List<x5.e>> Text = new h0<>("Text", true, n.f75151b, null, 8, null);

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private static final h0<x5.e> TextSubstitution = new h0<>("TextSubstitution", (z30.p) null, 2, (DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private static final h0<Boolean> IsShowingTextSubstitution = new h0<>("IsShowingTextSubstitution", (z30.p) null, 2, (DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private static final h0<x5.e> InputText = new h0<>("InputText", true);

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private static final h0<x5.e> EditableText = new h0<>("EditableText", true);

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private static final h0<z3> TextSelectionRange = new h0<>("TextSelectionRange", true);

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private static final h0<c6.t> ImeAction = new h0<>("ImeAction", true);

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private static final h0<Boolean> Selected = new h0<>("Selected", true);

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private static final h0<w5.a> ToggleableState = new h0<>("ToggleableState", true);

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private static final h0<l30.j0> Password = new h0<>("Password", true);

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private static final h0<String> Error = new h0<>("Error", true);

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private static final h0<z30.l<Object, Integer>> IndexForKey = new h0<>("IndexForKey", (z30.p) null, 2, (DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private static final h0<Boolean> IsEditable = new h0<>("IsEditable", (z30.p) null, 2, (DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private static final h0<Integer> MaxTextLength = new h0<>("MaxTextLength", (z30.p) null, 2, (DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private static final h0<e4> Shape = new h0<>("Shape", false, l.f75149b, null, 8, null);
    public static final int R = 8;

    /* JADX INFO: compiled from: SemanticsProperties.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "", "parentValue", "childValue", "a", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.jvm.internal.u implements z30.p<List<? extends String>, List<? extends String>, List<? extends String>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f75139b = new b();

        b() {
            super(2);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(List<String> list, List<String> list2) {
            List<String> listN1;
            if (list == null || (listN1 = kotlin.collections.u.n1(list)) == null) {
                return list2;
            }
            listN1.addAll(list2);
            return listN1;
        }
    }

    /* JADX INFO: compiled from: SemanticsProperties.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll30/j0;", "<unused var>", "a", "(Ll30/j0;Ll30/j0;)Ll30/j0;"}, k = 3, mv = {2, 0, 0})
    static final class g extends kotlin.jvm.internal.u implements z30.p<l30.j0, l30.j0, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final g f75144b = new g();

        g() {
            super(2);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l30.j0 invoke(l30.j0 j0Var, l30.j0 j0Var2) {
            throw new IllegalStateException("merge function called on unmergeable property IsDialog. A dialog should not be a child of a clickable/focusable node.");
        }
    }

    /* JADX INFO: compiled from: SemanticsProperties.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll30/j0;", "<unused var>", "a", "(Ll30/j0;Ll30/j0;)Ll30/j0;"}, k = 3, mv = {2, 0, 0})
    static final class h extends kotlin.jvm.internal.u implements z30.p<l30.j0, l30.j0, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final h f75145b = new h();

        h() {
            super(2);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l30.j0 invoke(l30.j0 j0Var, l30.j0 j0Var2) {
            throw new IllegalStateException("merge function called on unmergeable property IsPopup. A popup should not be a child of a clickable/focusable node.");
        }
    }

    /* JADX INFO: compiled from: SemanticsProperties.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "<unused var>", "a", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"}, k = 3, mv = {2, 0, 0})
    static final class j extends kotlin.jvm.internal.u implements z30.p<String, String, String> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final j f75147b = new j();

        j() {
            super(2);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str, String str2) {
            throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
        }
    }

    /* JADX INFO: compiled from: SemanticsProperties.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Lx5/e;", "parentValue", "childValue", "a", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;"}, k = 3, mv = {2, 0, 0})
    static final class n extends kotlin.jvm.internal.u implements z30.p<List<? extends x5.e>, List<? extends x5.e>, List<? extends x5.e>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final n f75151b = new n();

        n() {
            super(2);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<x5.e> invoke(List<x5.e> list, List<x5.e> list2) {
            List<x5.e> listN1;
            if (list == null || (listN1 = kotlin.collections.u.n1(list)) == null) {
                return list2;
            }
            listN1.addAll(list2);
            return listN1;
        }
    }

    private d0() {
    }

    public final h0<Integer> A() {
        return MaxTextLength;
    }

    public final h0<String> B() {
        return PaneTitle;
    }

    public final h0<l30.j0> C() {
        return Password;
    }

    public final h0<ProgressBarRangeInfo> D() {
        return ProgressBarRangeInfo;
    }

    public final h0<u5.l> E() {
        return Role;
    }

    public final h0<l30.j0> F() {
        return SelectableGroup;
    }

    public final h0<Boolean> G() {
        return Selected;
    }

    public final h0<e4> H() {
        return Shape;
    }

    public final h0<String> I() {
        return StateDescription;
    }

    public final h0<String> J() {
        return TestTag;
    }

    public final h0<List<x5.e>> K() {
        return Text;
    }

    public final h0<z3> L() {
        return TextSelectionRange;
    }

    public final h0<x5.e> M() {
        return TextSubstitution;
    }

    public final h0<w5.a> N() {
        return ToggleableState;
    }

    public final h0<Float> O() {
        return TraversalIndex;
    }

    public final h0<ScrollAxisRange> P() {
        return VerticalScrollAxisRange;
    }

    public final h0<CollectionInfo> a() {
        return CollectionInfo;
    }

    public final h0<u5.e> b() {
        return CollectionItemInfo;
    }

    public final h0<p4.v> c() {
        return ContentDataType;
    }

    public final h0<List<String>> d() {
        return ContentDescription;
    }

    public final h0<p4.x> e() {
        return ContentType;
    }

    public final h0<l30.j0> f() {
        return Disabled;
    }

    public final h0<x5.e> g() {
        return EditableText;
    }

    public final h0<String> h() {
        return Error;
    }

    public final h0<p4.z> i() {
        return FillableData;
    }

    public final h0<Boolean> j() {
        return Focused;
    }

    public final h0<l30.j0> k() {
        return Heading;
    }

    public final h0<l30.j0> l() {
        return HideFromAccessibility;
    }

    public final h0<ScrollAxisRange> m() {
        return HorizontalScrollAxisRange;
    }

    public final h0<c6.t> n() {
        return ImeAction;
    }

    public final h0<z30.l<Object, Integer>> o() {
        return IndexForKey;
    }

    public final h0<x5.e> p() {
        return InputText;
    }

    public final h0<l30.j0> q() {
        return InvisibleToUser;
    }

    public final h0<Boolean> r() {
        return IsContainer;
    }

    public final h0<l30.j0> s() {
        return IsDialog;
    }

    public final h0<Boolean> t() {
        return IsEditable;
    }

    public final h0<l30.j0> u() {
        return IsPopup;
    }

    public final h0<Boolean> v() {
        return IsSensitiveData;
    }

    public final h0<Boolean> w() {
        return IsShowingTextSubstitution;
    }

    public final h0<Boolean> x() {
        return IsTraversalGroup;
    }

    public final h0<l30.j0> y() {
        return LinkTestMarker;
    }

    public final h0<u5.i> z() {
        return LiveRegion;
    }

    /* JADX INFO: compiled from: SemanticsProperties.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lp4/v;", "parentValue", "<unused var>", "a", "(Lp4/v;Lp4/v;)Lp4/v;"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.jvm.internal.u implements z30.p<p4.v, p4.v, p4.v> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f75138b = new a();

        a() {
            super(2);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p4.v invoke(p4.v vVar, p4.v vVar2) {
            return vVar;
        }
    }

    /* JADX INFO: compiled from: SemanticsProperties.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lp4/x;", "parentValue", "<unused var>", "a", "(Lp4/x;Lp4/x;)Lp4/x;"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.jvm.internal.u implements z30.p<p4.x, p4.x, p4.x> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f75140b = new c();

        c() {
            super(2);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p4.x invoke(p4.x xVar, p4.x xVar2) {
            return xVar;
        }
    }

    /* JADX INFO: compiled from: SemanticsProperties.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lp4/z;", "parentValue", "<unused var>", "a", "(Lp4/z;Lp4/z;)Lp4/z;"}, k = 3, mv = {2, 0, 0})
    static final class d extends kotlin.jvm.internal.u implements z30.p<p4.z, p4.z, p4.z> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f75141b = new d();

        d() {
            super(2);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p4.z invoke(p4.z zVar, p4.z zVar2) {
            return zVar;
        }
    }

    /* JADX INFO: compiled from: SemanticsProperties.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ll30/j0;", "parentValue", "<unused var>", "a", "(Ll30/j0;Ll30/j0;)Ll30/j0;"}, k = 3, mv = {2, 0, 0})
    static final class e extends kotlin.jvm.internal.u implements z30.p<l30.j0, l30.j0, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f75142b = new e();

        e() {
            super(2);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l30.j0 invoke(l30.j0 j0Var, l30.j0 j0Var2) {
            return j0Var;
        }
    }

    /* JADX INFO: compiled from: SemanticsProperties.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ll30/j0;", "parentValue", "<unused var>", "a", "(Ll30/j0;Ll30/j0;)Ll30/j0;"}, k = 3, mv = {2, 0, 0})
    static final class f extends kotlin.jvm.internal.u implements z30.p<l30.j0, l30.j0, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final f f75143b = new f();

        f() {
            super(2);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l30.j0 invoke(l30.j0 j0Var, l30.j0 j0Var2) {
            return j0Var;
        }
    }

    /* JADX INFO: compiled from: SemanticsProperties.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ll30/j0;", "parentValue", "<unused var>", "a", "(Ll30/j0;Ll30/j0;)Ll30/j0;"}, k = 3, mv = {2, 0, 0})
    static final class i extends kotlin.jvm.internal.u implements z30.p<l30.j0, l30.j0, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final i f75146b = new i();

        i() {
            super(2);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l30.j0 invoke(l30.j0 j0Var, l30.j0 j0Var2) {
            return j0Var;
        }
    }

    /* JADX INFO: compiled from: SemanticsProperties.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lu5/l;", "parentValue", "<unused var>", "a", "(Lu5/l;I)Lu5/l;"}, k = 3, mv = {2, 0, 0})
    static final class k extends kotlin.jvm.internal.u implements z30.p<u5.l, u5.l, u5.l> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final k f75148b = new k();

        k() {
            super(2);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ u5.l invoke(u5.l lVar, u5.l lVar2) {
            return a(lVar, lVar2.getValue());
        }

        public final u5.l a(u5.l lVar, int i11) {
            return lVar;
        }
    }

    /* JADX INFO: compiled from: SemanticsProperties.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lv4/e4;", "parentValue", "<unused var>", "a", "(Lv4/e4;Lv4/e4;)Lv4/e4;"}, k = 3, mv = {2, 0, 0})
    static final class l extends kotlin.jvm.internal.u implements z30.p<e4, e4, e4> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final l f75149b = new l();

        l() {
            super(2);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final e4 invoke(e4 e4Var, e4 e4Var2) {
            return e4Var;
        }
    }

    /* JADX INFO: compiled from: SemanticsProperties.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "parentValue", "<unused var>", "a", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"}, k = 3, mv = {2, 0, 0})
    static final class m extends kotlin.jvm.internal.u implements z30.p<String, String, String> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final m f75150b = new m();

        m() {
            super(2);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str, String str2) {
            return str;
        }
    }

    /* JADX INFO: compiled from: SemanticsProperties.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "parentValue", "<unused var>", "a", "(Ljava/lang/Float;F)Ljava/lang/Float;"}, k = 3, mv = {2, 0, 0})
    static final class o extends kotlin.jvm.internal.u implements z30.p<Float, Float, Float> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final o f75152b = new o();

        o() {
            super(2);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ Float invoke(Float f11, Float f12) {
            return a(f11, f12.floatValue());
        }

        public final Float a(Float f11, float f12) {
            return f11;
        }
    }
}
