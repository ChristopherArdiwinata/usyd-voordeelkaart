package v50;

import java.util.List;

/* JADX INFO: compiled from: RenderingUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class j0 {
    public static final String b(t50.d dVar) {
        kotlin.jvm.internal.s.i(dVar, "<this>");
        return g(dVar.h());
    }

    public static final String c(t50.f fVar) {
        kotlin.jvm.internal.s.i(fVar, "<this>");
        if (!i(fVar)) {
            String strB = fVar.b();
            kotlin.jvm.internal.s.h(strB, "asString(...)");
            return strB;
        }
        StringBuilder sb2 = new StringBuilder();
        String strB2 = fVar.b();
        kotlin.jvm.internal.s.h(strB2, "asString(...)");
        sb2.append('`' + strB2);
        sb2.append('`');
        return sb2.toString();
    }

    public static final String d(String lowerRendered, String upperRendered, z30.a<String> renderKotlinCollectionsPrefix, z30.a<String> renderKotlinPrefix, z30.l<? super String, String> escape) {
        kotlin.jvm.internal.s.i(lowerRendered, "lowerRendered");
        kotlin.jvm.internal.s.i(upperRendered, "upperRendered");
        kotlin.jvm.internal.s.i(renderKotlinCollectionsPrefix, "renderKotlinCollectionsPrefix");
        kotlin.jvm.internal.s.i(renderKotlinPrefix, "renderKotlinPrefix");
        kotlin.jvm.internal.s.i(escape, "escape");
        String strInvoke = renderKotlinCollectionsPrefix.invoke();
        String strH = h(lowerRendered, strInvoke + "Mutable", upperRendered, strInvoke, strInvoke + "(Mutable)");
        if (strH != null) {
            return strH;
        }
        String strH2 = h(lowerRendered, strInvoke + "MutableMap.MutableEntry", upperRendered, strInvoke + "Map.Entry", strInvoke + "(Mutable)Map.(Mutable)Entry");
        if (strH2 != null) {
            return strH2;
        }
        String strInvoke2 = renderKotlinPrefix.invoke();
        String strH3 = h(lowerRendered, strInvoke2 + escape.invoke("Array<"), upperRendered, strInvoke2 + escape.invoke("Array<out "), strInvoke2 + escape.invoke("Array<(out) "));
        if (strH3 != null) {
            return strH3;
        }
        return null;
    }

    public static /* synthetic */ String e(String str, String str2, z30.a aVar, z30.a aVar2, z30.l lVar, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            lVar = i0.f80187a;
        }
        return d(str, str2, aVar, aVar2, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String f(String it) {
        kotlin.jvm.internal.s.i(it, "it");
        return it;
    }

    public static final String g(List<t50.f> pathSegments) {
        kotlin.jvm.internal.s.i(pathSegments, "pathSegments");
        StringBuilder sb2 = new StringBuilder();
        for (t50.f fVar : pathSegments) {
            if (sb2.length() > 0) {
                sb2.append(".");
            }
            sb2.append(c(fVar));
        }
        return sb2.toString();
    }

    public static final String h(String lowerRendered, String lowerPrefix, String upperRendered, String upperPrefix, String foldedPrefix) {
        kotlin.jvm.internal.s.i(lowerRendered, "lowerRendered");
        kotlin.jvm.internal.s.i(lowerPrefix, "lowerPrefix");
        kotlin.jvm.internal.s.i(upperRendered, "upperRendered");
        kotlin.jvm.internal.s.i(upperPrefix, "upperPrefix");
        kotlin.jvm.internal.s.i(foldedPrefix, "foldedPrefix");
        if (x60.r.V(lowerRendered, lowerPrefix, false, 2, null) && x60.r.V(upperRendered, upperPrefix, false, 2, null)) {
            String strSubstring = lowerRendered.substring(lowerPrefix.length());
            kotlin.jvm.internal.s.h(strSubstring, "substring(...)");
            String strSubstring2 = upperRendered.substring(upperPrefix.length());
            kotlin.jvm.internal.s.h(strSubstring2, "substring(...)");
            String str = foldedPrefix + strSubstring;
            if (kotlin.jvm.internal.s.e(strSubstring, strSubstring2)) {
                return str;
            }
            if (j(strSubstring, strSubstring2)) {
                return str + '!';
            }
        }
        return null;
    }

    private static final boolean i(t50.f fVar) {
        String strB = fVar.b();
        kotlin.jvm.internal.s.h(strB, "asString(...)");
        if (d0.f80181a.contains(strB)) {
            return true;
        }
        for (int i11 = 0; i11 < strB.length(); i11++) {
            char cCharAt = strB.charAt(i11);
            if (!Character.isLetterOrDigit(cCharAt) && cCharAt != '_') {
                return true;
            }
        }
        return strB.length() == 0 || !Character.isJavaIdentifierStart(strB.codePointAt(0));
    }

    public static final boolean j(String lower, String upper) {
        kotlin.jvm.internal.s.i(lower, "lower");
        kotlin.jvm.internal.s.i(upper, "upper");
        if (kotlin.jvm.internal.s.e(lower, x60.r.P(upper, "?", "", false, 4, null))) {
            return true;
        }
        if (x60.r.G(upper, "?", false, 2, null)) {
            if (kotlin.jvm.internal.s.e(lower + '?', upper)) {
                return true;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('(');
        sb2.append(lower);
        sb2.append(")?");
        return kotlin.jvm.internal.s.e(sb2.toString(), upper);
    }
}
