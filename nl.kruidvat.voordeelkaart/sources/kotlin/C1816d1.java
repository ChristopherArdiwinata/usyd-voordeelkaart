package kotlin;

import android.net.Uri;
import android.os.Bundle;
import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.m;
import l30.n;
import l30.q;
import l30.z;
import x60.MatchGroup;
import x60.k;
import x60.o;
import x60.r;
import z30.l;

/* JADX INFO: renamed from: e9.d1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NavDeepLink.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b&\u0018\u0000 \u0084\u00012\u00020\u0001:\u0004[YSWB'\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J1\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00022\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\n\u0010\r\u001a\u00060\u000bj\u0002`\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u000e\u0010\b\u001a\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\u00132\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\u00132\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J;\u0010 \u001a\u00020\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00022\n\u0010\u001c\u001a\u00060\u001aj\u0002`\u001b2\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001dH\u0002¢\u0006\u0004\b \u0010!J9\u0010$\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\"2\n\u0010\u001c\u001a\u00060\u001aj\u0002`\u001b2\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001dH\u0002¢\u0006\u0004\b$\u0010%J=\u0010'\u001a\u00020\u00132\n\u0010&\u001a\u00060\u0011j\u0002`\u00122\n\u0010\u001c\u001a\u00060\u001aj\u0002`\u001b2\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001dH\u0002¢\u0006\u0004\b'\u0010(JG\u0010-\u001a\u00020\u00132\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00020)2\u0006\u0010,\u001a\u00020+2\n\u0010\u001c\u001a\u00060\u001aj\u0002`\u001b2\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001dH\u0002¢\u0006\u0004\b-\u0010.J5\u00102\u001a\u00020\u000e2\n\u0010\u001c\u001a\u00060\u001aj\u0002`\u001b2\u0006\u0010/\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u00022\b\u00101\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b2\u00103J7\u00104\u001a\u00020\u00132\n\u0010\u001c\u001a\u00060\u001aj\u0002`\u001b2\u0006\u0010/\u001a\u00020\u00022\b\u00100\u001a\u0004\u0018\u00010\u00022\b\u00101\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u000eH\u0002¢\u0006\u0004\b6\u00107J\u001b\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020+08H\u0002¢\u0006\u0004\b9\u0010:J#\u0010<\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\t\u0012\u0004\u0012\u00020\u0002\u0018\u00010;H\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u000eH\u0002¢\u0006\u0004\b>\u00107J\u0013\u0010?\u001a\u00020\u0002*\u00020\u0002H\u0002¢\u0006\u0004\b?\u0010@J\u0017\u0010C\u001a\u00020\u00132\u0006\u0010B\u001a\u00020AH\u0000¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020E2\u0006\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\bF\u0010GJ9\u0010H\u001a\n\u0018\u00010\u001aj\u0004\u0018\u0001`\u001b2\n\u0010&\u001a\u00060\u0011j\u0002`\u00122\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001dH\u0007¢\u0006\u0004\bH\u0010IJ9\u0010J\u001a\u00060\u001aj\u0002`\u001b2\u000e\u0010&\u001a\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u00122\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001dH\u0000¢\u0006\u0004\bJ\u0010IJ\u001f\u0010L\u001a\u00020E2\u000e\u0010K\u001a\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u0012H\u0000¢\u0006\u0004\bL\u0010MJ\u001a\u0010O\u001a\u00020\u00132\b\u0010N\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020EH\u0016¢\u0006\u0004\bQ\u0010RR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bW\u0010T\u001a\u0004\bX\u0010VR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bY\u0010T\u001a\u0004\bZ\u0010VR\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010_\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010TR\u001d\u0010e\u001a\u0004\u0018\u00010`8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010dR\u001b\u0010i\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bf\u0010b\u001a\u0004\bg\u0010hR'\u0010l\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020+088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bj\u0010b\u001a\u0004\bk\u0010:R\u0016\u0010o\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR/\u0010q\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\t\u0012\u0004\u0012\u00020\u0002\u0018\u00010;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010b\u001a\u0004\bp\u0010=R!\u0010t\u001a\b\u0012\u0004\u0012\u00020\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010b\u001a\u0004\br\u0010sR\u001d\u0010w\u001a\u0004\u0018\u00010\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bu\u0010b\u001a\u0004\bv\u0010VR\u001d\u0010z\u001a\u0004\u0018\u00010`8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bx\u0010b\u001a\u0004\by\u0010dR\u0018\u0010|\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010TR\u001d\u0010\u007f\u001a\u0004\u0018\u00010`8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b}\u0010b\u001a\u0004\b~\u0010dR.\u0010\u0083\u0001\u001a\u00020\u00132\u0006\u00100\u001a\u00020\u00138G@@X\u0086\u000e¢\u0006\u0015\n\u0004\bX\u0010n\u001a\u0005\b\u0080\u0001\u0010h\"\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001c\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00020\u00020)8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0084\u0001\u0010s¨\u0006\u0086\u0001"}, d2 = {"Le9/d1;", "", "", "uriPattern", "action", "mimeType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "uri", "", "args", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "uriRegex", "Ll30/j0;", "j", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/StringBuilder;)V", "Landroid/net/Uri;", "Landroidx/navigation/NavUri;", "", "M", "(Landroid/net/Uri;)Z", "K", "(Ljava/lang/String;)Z", i.f21760u, "fragment", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "savedState", "", "Le9/z;", "arguments", "A", "(Ljava/lang/String;Landroid/os/Bundle;Ljava/util/Map;)V", "Lx60/k;", "result", "y", "(Lx60/k;Landroid/os/Bundle;Ljava/util/Map;)Z", "deepLink", "z", "(Landroid/net/Uri;Landroid/os/Bundle;Ljava/util/Map;)Z", "", "inputParams", "Le9/d1$d;", "storedParam", m20.a.f49005b, "(Ljava/util/List;Le9/d1$d;Landroid/os/Bundle;Ljava/util/Map;)Z", "name", "value", "argument", i.f21752m, "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;Le9/z;)V", "Q", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;Le9/z;)Z", "U", "()V", "", "V", "()Ljava/util/Map;", "Ll30/s;", "R", "()Ll30/s;", "T", "Y", "(Ljava/lang/String;)Ljava/lang/String;", "Le9/h1;", "deepLinkRequest", "N", "(Le9/h1;)Z", "", "C", "(Ljava/lang/String;)I", "v", "(Landroid/net/Uri;Ljava/util/Map;)Landroid/os/Bundle;", "x", "requestedLink", "k", "(Landroid/net/Uri;)I", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "Ljava/lang/String;", "G", "()Ljava/lang/String;", "b", "p", "c", "B", "d", "Ljava/util/List;", "pathArgs", "e", "pathRegex", "Lx60/o;", "f", "Ll30/m;", "E", "()Lx60/o;", "pathPattern", "g", "I", "()Z", "isParameterizedQuery", "h", "F", "queryArgsMap", "i", "Z", "isSingleQueryParamValueOnly", "s", "fragArgsAndRegex", "r", "()Ljava/util/List;", "fragArgs", "l", "u", "fragRegex", "m", "t", "fragPattern", "n", "mimeTypeRegex", "o", m20.a.f49006c, "mimeTypePattern", i.f21753n, "setExactDeepLink$navigation_common_release", "(Z)V", "isExactDeepLink", "q", "argumentsNames", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1816d1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final b f25084q = new b(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final o f25085r = new o("^[a-zA-Z]+[+\\w\\-.]*:");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final o f25086s = new o("\\{(.+?)\\}");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final o f25087t = new o("http[s]?://");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final o f25088u = new o(".*");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final o f25089v = new o("([^/]*?|)");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final o f25090w = new o("^[^?#]+\\?([^#]*).*");

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String uriPattern;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String action;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String mimeType;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String pathRegex;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final m queryArgsMap;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean isSingleQueryParamValueOnly;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final m fragArgsAndRegex;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final m fragArgs;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final m fragRegex;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final m fragPattern;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private String mimeTypeRegex;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final m mimeTypePattern;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private boolean isExactDeepLink;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final List<String> pathArgs = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final m pathPattern = n.b(new z30.a() { // from class: e9.u0
        @Override // z30.a
        public final Object invoke() {
            return C1816d1.W(this.f25221a);
        }
    });

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final m isParameterizedQuery = n.b(new z30.a() { // from class: e9.v0
        @Override // z30.a
        public final Object invoke() {
            return Boolean.valueOf(C1816d1.J(this.f25229a));
        }
    });

    /* JADX INFO: renamed from: e9.d1$a */
    /* JADX INFO: compiled from: NavDeepLink.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00062\u00020\u0001:\u0001\rB\t\b\u0017¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0007J\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u000fR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u000f¨\u0006\u0010"}, d2 = {"Le9/d1$a;", "", "<init>", "()V", "", "uriPattern", "d", "(Ljava/lang/String;)Le9/d1$a;", "action", "b", "mimeType", "c", "Le9/d1;", "a", "()Le9/d1;", "Ljava/lang/String;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private String uriPattern;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private String action;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private String mimeType;

        public final C1816d1 a() {
            return new C1816d1(this.uriPattern, this.action, this.mimeType);
        }

        public final a b(String action) {
            s.i(action, "action");
            if (action.length() <= 0) {
                throw new IllegalArgumentException("The NavDeepLink cannot have an empty action.");
            }
            this.action = action;
            return this;
        }

        public final a c(String mimeType) {
            s.i(mimeType, "mimeType");
            this.mimeType = mimeType;
            return this;
        }

        public final a d(String uriPattern) {
            s.i(uriPattern, "uriPattern");
            this.uriPattern = uriPattern;
            return this;
        }
    }

    /* JADX INFO: renamed from: e9.d1$b */
    /* JADX INFO: compiled from: NavDeepLink.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Le9/d1$b;", "", "<init>", "()V", "Lx60/o;", "SCHEME_PATTERN", "Lx60/o;", "FILL_IN_PATTERN", "SCHEME_REGEX", "WILDCARD_REGEX", "PATH_REGEX", "QUERY_PATTERN", "", "ANY_SYMBOLS_IN_THE_TAIL", "Ljava/lang/String;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: e9.d1$c */
    /* JADX INFO: compiled from: NavDeepLink.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\b\u0010\tR\"\u0010\u000e\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u0005R\"\u0010\u0011\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u0005¨\u0006\u0012"}, d2 = {"Le9/d1$c;", "", "", "mimeType", "<init>", "(Ljava/lang/String;)V", "other", "", "a", "(Le9/d1$c;)I", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "setType", "type", "b", "setSubType", "subType", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class c implements Comparable<c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private String type;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private String subType;

        public c(String mimeType) {
            List listN;
            s.i(mimeType, "mimeType");
            List<String> listM = new o("/").m(mimeType, 0);
            if (listM.isEmpty()) {
                listN = u.n();
            } else {
                ListIterator<String> listIterator = listM.listIterator(listM.size());
                while (listIterator.hasPrevious()) {
                    if (listIterator.previous().length() != 0) {
                        listN = u.b1(listM, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                listN = u.n();
            }
            this.type = (String) listN.get(0);
            this.subType = (String) listN.get(1);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(c other) {
            s.i(other, "other");
            int i11 = s.e(this.type, other.type) ? 2 : 0;
            return s.e(this.subType, other.subType) ? i11 + 1 : i11;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getSubType() {
            return this.subType;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getType() {
            return this.type;
        }
    }

    /* JADX INFO: renamed from: e9.d1$d */
    /* JADX INFO: compiled from: NavDeepLink.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR$\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\bR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0013"}, d2 = {"Le9/d1$d;", "", "<init>", "()V", "", "name", "Ll30/j0;", "a", "(Ljava/lang/String;)V", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "d", "paramRegex", "", "b", "Ljava/util/List;", "()Ljava/util/List;", "arguments", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private String paramRegex;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final List<String> arguments = new ArrayList();

        public final void a(String name) {
            s.i(name, "name");
            this.arguments.add(name);
        }

        public final List<String> b() {
            return this.arguments;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getParamRegex() {
            return this.paramRegex;
        }

        public final void d(String str) {
            this.paramRegex = str;
        }
    }

    public C1816d1(String str, String str2, String str3) {
        this.uriPattern = str;
        this.action = str2;
        this.mimeType = str3;
        q qVar = q.NONE;
        this.queryArgsMap = n.a(qVar, new z30.a() { // from class: e9.w0
            @Override // z30.a
            public final Object invoke() {
                return C1816d1.X(this.f25254a);
            }
        });
        this.fragArgsAndRegex = n.a(qVar, new z30.a() { // from class: e9.x0
            @Override // z30.a
            public final Object invoke() {
                return C1816d1.l(this.f25267a);
            }
        });
        this.fragArgs = n.a(qVar, new z30.a() { // from class: e9.y0
            @Override // z30.a
            public final Object invoke() {
                return C1816d1.m(this.f25270a);
            }
        });
        this.fragRegex = n.a(qVar, new z30.a() { // from class: e9.z0
            @Override // z30.a
            public final Object invoke() {
                return C1816d1.o(this.f25305a);
            }
        });
        this.fragPattern = n.b(new z30.a() { // from class: e9.a1
            @Override // z30.a
            public final Object invoke() {
                return C1816d1.n(this.f25060a);
            }
        });
        this.mimeTypePattern = n.b(new z30.a() { // from class: e9.b1
            @Override // z30.a
            public final Object invoke() {
                return C1816d1.O(this.f25061a);
            }
        });
        U();
        T();
    }

    private final void A(String fragment, Bundle savedState, Map<String, C1896z> arguments) {
        k kVarI;
        String value;
        o oVarT = t();
        if (oVarT == null || (kVarI = oVarT.i(String.valueOf(fragment))) == null) {
            return;
        }
        List<String> listR = r();
        ArrayList arrayList = new ArrayList(u.y(listR, 10));
        int i11 = 0;
        for (Object obj : listR) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                u.x();
            }
            String str = (String) obj;
            MatchGroup matchGroup = kVarI.getGroups().get(i12);
            String strA = (matchGroup == null || (value = matchGroup.getValue()) == null) ? null : C1809b2.f25062a.a(value);
            if (strA == null) {
                strA = "";
            }
            try {
                P(savedState, str, strA, arguments.get(str));
                arrayList.add(j0.f45804a);
                i11 = i12;
            } catch (IllegalArgumentException unused) {
                return;
            }
        }
    }

    private final o D() {
        return (o) this.mimeTypePattern.getValue();
    }

    private final o E() {
        return (o) this.pathPattern.getValue();
    }

    private final Map<String, d> F() {
        return (Map) this.queryArgsMap.getValue();
    }

    private final boolean I() {
        return ((Boolean) this.isParameterizedQuery.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean J(C1816d1 c1816d1) {
        String str = c1816d1.uriPattern;
        return str != null && f25090w.j(str);
    }

    private final boolean K(String action) {
        String str = this.action;
        if (str == null) {
            return true;
        }
        if (action == null) {
            return false;
        }
        return s.e(str, action);
    }

    private final boolean L(String mimeType) {
        if (this.mimeType == null) {
            return true;
        }
        if (mimeType == null) {
            return false;
        }
        o oVarD = D();
        s.f(oVarD);
        return oVarD.j(mimeType);
    }

    private final boolean M(Uri uri) {
        if (E() == null) {
            return true;
        }
        if (uri == null) {
            return false;
        }
        o oVarE = E();
        s.f(oVarE);
        return oVarE.j(uri.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o O(C1816d1 c1816d1) {
        String str = c1816d1.mimeTypeRegex;
        if (str != null) {
            return new o(str);
        }
        return null;
    }

    private final void P(Bundle savedState, String name, String value, C1896z argument) {
        if (argument != null) {
            argument.a().d(savedState, name, value);
        } else {
            ba.i.r(ba.i.a(savedState), name, value);
        }
    }

    private final boolean Q(Bundle savedState, String name, String value, C1896z argument) {
        if (!ba.b.b(ba.b.a(savedState), name)) {
            return true;
        }
        if (argument == null) {
            return false;
        }
        AbstractC1895y1<Object> abstractC1895y1A = argument.a();
        abstractC1895y1A.e(savedState, name, value, abstractC1895y1A.a(savedState, name));
        return false;
    }

    private final l30.s<List<String>, String> R() {
        String str = this.uriPattern;
        if (str == null) {
            return null;
        }
        C1809b2 c1809b2 = C1809b2.f25062a;
        if (c1809b2.d(str).getFragment() == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String fragment = c1809b2.d(this.uriPattern).getFragment();
        StringBuilder sb2 = new StringBuilder();
        s.f(fragment);
        j(fragment, arrayList, sb2);
        return z.a(arrayList, sb2.toString());
    }

    private final boolean S(List<String> inputParams, d storedParam, Bundle savedState, Map<String, C1896z> arguments) {
        l30.s[] sVarArr;
        Object objValueOf;
        Map mapI = r0.i();
        if (mapI.isEmpty()) {
            sVarArr = new l30.s[0];
        } else {
            ArrayList arrayList = new ArrayList(mapI.size());
            for (Map.Entry entry : mapI.entrySet()) {
                arrayList.add(z.a((String) entry.getKey(), entry.getValue()));
            }
            sVarArr = (l30.s[]) arrayList.toArray(new l30.s[0]);
        }
        Bundle bundleB = j7.c.b((l30.s[]) Arrays.copyOf(sVarArr, sVarArr.length));
        ba.i.a(bundleB);
        Iterator<T> it = storedParam.b().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            C1896z c1896z = arguments.get(str);
            AbstractC1895y1<Object> abstractC1895y1A = c1896z != null ? c1896z.a() : null;
            if ((abstractC1895y1A instanceof AbstractC1830h) && !c1896z.getIsDefaultValuePresent()) {
                AbstractC1830h abstractC1830h = (AbstractC1830h) abstractC1895y1A;
                abstractC1830h.h(bundleB, str, abstractC1830h.k());
            }
        }
        for (String str2 : inputParams) {
            String paramRegex = storedParam.getParamRegex();
            k kVarI = paramRegex != null ? new o(paramRegex).i(str2) : null;
            if (kVarI == null) {
                return false;
            }
            List<String> listB = storedParam.b();
            ArrayList arrayList2 = new ArrayList(u.y(listB, 10));
            int i11 = 0;
            for (Object obj : listB) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    u.x();
                }
                String str3 = (String) obj;
                MatchGroup matchGroup = kVarI.getGroups().get(i12);
                String value = matchGroup != null ? matchGroup.getValue() : null;
                if (value == null) {
                    value = "";
                }
                C1896z c1896z2 = arguments.get(str3);
                try {
                    if (ba.b.b(ba.b.a(bundleB), str3)) {
                        objValueOf = Boolean.valueOf(Q(bundleB, str3, value, c1896z2));
                    } else {
                        P(bundleB, str3, value, c1896z2);
                        objValueOf = j0.f45804a;
                    }
                } catch (IllegalArgumentException unused) {
                    objValueOf = j0.f45804a;
                }
                arrayList2.add(objValueOf);
                i11 = i12;
            }
        }
        ba.i.b(ba.i.a(savedState), bundleB);
        return true;
    }

    private final void T() {
        if (this.mimeType == null) {
            return;
        }
        if (!new o("^[\\s\\S]+/[\\s\\S]+$").j(this.mimeType)) {
            throw new IllegalArgumentException(("The given mimeType " + this.mimeType + " does not match to required \"type/subtype\" format").toString());
        }
        c cVar = new c(this.mimeType);
        this.mimeTypeRegex = r.P("^(" + cVar.getType() + "|[*]+)/(" + cVar.getSubType() + "|[*]+)$", "*|[*]", "[\\s\\S]", false, 4, null);
    }

    private final void U() {
        if (this.uriPattern == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("^");
        if (!f25085r.b(this.uriPattern)) {
            sb2.append(f25087t.h());
        }
        boolean z11 = false;
        k kVarD = o.d(new o("(\\?|#|$)"), this.uriPattern, 0, 2, null);
        if (kVarD != null) {
            String strSubstring = this.uriPattern.substring(0, kVarD.c().getFirst());
            s.h(strSubstring, "substring(...)");
            j(strSubstring, this.pathArgs, sb2);
            if (!f25088u.b(sb2) && !f25089v.b(sb2)) {
                z11 = true;
            }
            this.isExactDeepLink = z11;
            sb2.append("($|(\\?(.)*)|(#(.)*))");
        }
        String string = sb2.toString();
        s.h(string, "toString(...)");
        this.pathRegex = Y(string);
    }

    private final Map<String, d> V() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (I()) {
            C1809b2 c1809b2 = C1809b2.f25062a;
            String str = this.uriPattern;
            s.f(str);
            Uri uriD = c1809b2.d(str);
            for (String str2 : uriD.getQueryParameterNames()) {
                StringBuilder sb2 = new StringBuilder();
                List<String> queryParameters = uriD.getQueryParameters(str2);
                if (queryParameters.size() > 1) {
                    throw new IllegalArgumentException(("Query parameter " + str2 + " must only be present once in " + this.uriPattern + ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance.").toString());
                }
                String str3 = (String) u.u0(queryParameters);
                if (str3 == null) {
                    this.isSingleQueryParamValueOnly = true;
                    str3 = str2;
                }
                int last = 0;
                d dVar = new d();
                for (k kVarD = o.d(f25086s, str3, 0, 2, null); kVarD != null; kVarD = kVarD.next()) {
                    MatchGroup matchGroup = kVarD.getGroups().get(1);
                    s.f(matchGroup);
                    dVar.a(matchGroup.getValue());
                    if (kVarD.c().getFirst() > last) {
                        String strSubstring = str3.substring(last, kVarD.c().getFirst());
                        s.h(strSubstring, "substring(...)");
                        sb2.append(o.INSTANCE.c(strSubstring));
                    }
                    sb2.append("([\\s\\S]+?)?");
                    last = kVarD.c().getLast() + 1;
                }
                if (last < str3.length()) {
                    o.Companion companion = o.INSTANCE;
                    String strSubstring2 = str3.substring(last);
                    s.h(strSubstring2, "substring(...)");
                    sb2.append(companion.c(strSubstring2));
                }
                sb2.append("$");
                String string = sb2.toString();
                s.h(string, "toString(...)");
                dVar.d(Y(string));
                linkedHashMap.put(str2, dVar);
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o W(C1816d1 c1816d1) {
        String str = c1816d1.pathRegex;
        if (str != null) {
            return new o(str, x60.q.IGNORE_CASE);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map X(C1816d1 c1816d1) {
        return c1816d1.V();
    }

    private final String Y(String str) {
        return (r.b0(str, "\\Q", false, 2, null) && r.b0(str, "\\E", false, 2, null)) ? r.P(str, ".*", "\\E.*\\Q", false, 4, null) : r.b0(str, "\\.\\*", false, 2, null) ? r.P(str, "\\.\\*", ".*", false, 4, null) : str;
    }

    private final void j(String uri, List<String> args, StringBuilder uriRegex) {
        int last = 0;
        for (k kVarD = o.d(f25086s, uri, 0, 2, null); kVarD != null; kVarD = kVarD.next()) {
            MatchGroup matchGroup = kVarD.getGroups().get(1);
            s.f(matchGroup);
            args.add(matchGroup.getValue());
            if (kVarD.c().getFirst() > last) {
                o.Companion companion = o.INSTANCE;
                String strSubstring = uri.substring(last, kVarD.c().getFirst());
                s.h(strSubstring, "substring(...)");
                uriRegex.append(companion.c(strSubstring));
            }
            uriRegex.append(f25089v.h());
            last = kVarD.c().getLast() + 1;
        }
        if (last < uri.length()) {
            o.Companion companion2 = o.INSTANCE;
            String strSubstring2 = uri.substring(last);
            s.h(strSubstring2, "substring(...)");
            uriRegex.append(companion2.c(strSubstring2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.s l(C1816d1 c1816d1) {
        return c1816d1.R();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List m(C1816d1 c1816d1) {
        List<String> listC;
        l30.s<List<String>, String> sVarS = c1816d1.s();
        return (sVarS == null || (listC = sVarS.c()) == null) ? new ArrayList() : listC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o n(C1816d1 c1816d1) {
        String strU = c1816d1.u();
        if (strU != null) {
            return new o(strU, x60.q.IGNORE_CASE);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String o(C1816d1 c1816d1) {
        l30.s<List<String>, String> sVarS = c1816d1.s();
        if (sVarS != null) {
            return sVarS.d();
        }
        return null;
    }

    private final List<String> r() {
        return (List) this.fragArgs.getValue();
    }

    private final l30.s<List<String>, String> s() {
        return (l30.s) this.fragArgsAndRegex.getValue();
    }

    private final o t() {
        return (o) this.fragPattern.getValue();
    }

    private final String u() {
        return (String) this.fragRegex.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean w(Bundle bundle, String argName) {
        s.i(argName, "argName");
        return !ba.b.b(ba.b.a(bundle), argName);
    }

    private final boolean y(k result, Bundle savedState, Map<String, C1896z> arguments) {
        String value;
        List<String> list = this.pathArgs;
        ArrayList arrayList = new ArrayList(u.y(list, 10));
        int i11 = 0;
        for (Object obj : list) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                u.x();
            }
            String str = (String) obj;
            MatchGroup matchGroup = result.getGroups().get(i12);
            String strA = (matchGroup == null || (value = matchGroup.getValue()) == null) ? null : C1809b2.f25062a.a(value);
            if (strA == null) {
                strA = "";
            }
            try {
                P(savedState, str, strA, arguments.get(str));
                arrayList.add(j0.f45804a);
                i11 = i12;
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }
        return true;
    }

    private final boolean z(Uri deepLink, Bundle savedState, Map<String, C1896z> arguments) {
        String query;
        for (Map.Entry<String, d> entry : F().entrySet()) {
            String key = entry.getKey();
            d value = entry.getValue();
            List<String> queryParameters = deepLink.getQueryParameters(key);
            if (this.isSingleQueryParamValueOnly && (query = deepLink.getQuery()) != null && !s.e(query, deepLink.toString())) {
                queryParameters = u.e(query);
            }
            if (!S(queryParameters, value, savedState, arguments)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final String getMimeType() {
        return this.mimeType;
    }

    public final int C(String mimeType) {
        s.i(mimeType, "mimeType");
        if (this.mimeType == null) {
            return -1;
        }
        o oVarD = D();
        s.f(oVarD);
        if (oVarD.j(mimeType)) {
            return new c(this.mimeType).compareTo(new c(mimeType));
        }
        return -1;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final String getUriPattern() {
        return this.uriPattern;
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final boolean getIsExactDeepLink() {
        return this.isExactDeepLink;
    }

    public final boolean N(C1832h1 deepLinkRequest) {
        s.i(deepLinkRequest, "deepLinkRequest");
        return M(deepLinkRequest.getUri()) && K(deepLinkRequest.getAction()) && L(deepLinkRequest.getMimeType());
    }

    public boolean equals(Object other) {
        if (other != null && (other instanceof C1816d1)) {
            C1816d1 c1816d1 = (C1816d1) other;
            if (s.e(this.uriPattern, c1816d1.uriPattern) && s.e(this.action, c1816d1.action) && s.e(this.mimeType, c1816d1.mimeType)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.uriPattern;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.action;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.mimeType;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final int k(Uri requestedLink) {
        if (requestedLink == null || this.uriPattern == null) {
            return 0;
        }
        return u.y0(requestedLink.getPathSegments(), C1809b2.f25062a.d(this.uriPattern).getPathSegments()).size();
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    public final List<String> q() {
        List<String> list = this.pathArgs;
        Collection<d> collectionValues = F().values();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            u.D(arrayList, ((d) it.next()).b());
        }
        return u.P0(u.P0(list, arrayList), r());
    }

    public final Bundle v(Uri deepLink, Map<String, C1896z> arguments) {
        k kVarI;
        l30.s[] sVarArr;
        s.i(deepLink, "deepLink");
        s.i(arguments, "arguments");
        o oVarE = E();
        if (oVarE == null || (kVarI = oVarE.i(deepLink.toString())) == null) {
            return null;
        }
        Map mapI = r0.i();
        if (mapI.isEmpty()) {
            sVarArr = new l30.s[0];
        } else {
            ArrayList arrayList = new ArrayList(mapI.size());
            for (Map.Entry entry : mapI.entrySet()) {
                arrayList.add(z.a((String) entry.getKey(), entry.getValue()));
            }
            sVarArr = (l30.s[]) arrayList.toArray(new l30.s[0]);
        }
        final Bundle bundleB = j7.c.b((l30.s[]) Arrays.copyOf(sVarArr, sVarArr.length));
        ba.i.a(bundleB);
        if (!y(kVarI, bundleB, arguments)) {
            return null;
        }
        if (I() && !z(deepLink, bundleB, arguments)) {
            return null;
        }
        A(deepLink.getFragment(), bundleB, arguments);
        if (C1807b0.a(arguments, new l() { // from class: e9.c1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C1816d1.w(bundleB, (String) obj));
            }
        }).isEmpty()) {
            return bundleB;
        }
        return null;
    }

    public final Bundle x(Uri deepLink, Map<String, C1896z> arguments) {
        l30.s[] sVarArr;
        o oVarE;
        k kVarI;
        s.i(arguments, "arguments");
        Map mapI = r0.i();
        if (mapI.isEmpty()) {
            sVarArr = new l30.s[0];
        } else {
            ArrayList arrayList = new ArrayList(mapI.size());
            for (Map.Entry entry : mapI.entrySet()) {
                arrayList.add(z.a((String) entry.getKey(), entry.getValue()));
            }
            sVarArr = (l30.s[]) arrayList.toArray(new l30.s[0]);
        }
        Bundle bundleB = j7.c.b((l30.s[]) Arrays.copyOf(sVarArr, sVarArr.length));
        ba.i.a(bundleB);
        if (deepLink != null && (oVarE = E()) != null && (kVarI = oVarE.i(deepLink.toString())) != null) {
            y(kVarI, bundleB, arguments);
            if (I()) {
                z(deepLink, bundleB, arguments);
            }
        }
        return bundleB;
    }
}
