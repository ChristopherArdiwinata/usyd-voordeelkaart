package kotlin;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import androidx.core.app.d;
import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.AbstractC1837i2;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import w60.k;
import x60.r;
import z30.l;

/* JADX INFO: renamed from: e9.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityNavigator.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@AbstractC1837i2.b("activity")
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003 !\"B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ=\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\f\u001a\u00020\u00022\u000e\u0010\u000f\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00038G¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006#"}, d2 = {"Le9/c;", "Le9/i2;", "Le9/c$b;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "q", "()Le9/c$b;", "", "o", "()Z", "destination", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "args", "Le9/v1;", "navOptions", "Le9/i2$a;", "navigatorExtras", "Le9/j1;", "s", "(Le9/c$b;Landroid/os/Bundle;Le9/v1;Le9/i2$a;)Le9/j1;", "d", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Landroid/app/Activity;", "e", "Landroid/app/Activity;", "hostActivity", "f", "b", "c", "a", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class C1810c extends AbstractC1837i2<b> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Activity hostActivity;

    /* JADX INFO: renamed from: e9.c$b */
    /* JADX INFO: compiled from: ActivityNavigator.android.kt */
    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0015\u0010\u000eJ\u0017\u0010\u0018\u001a\u00020\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u001b\u0010\u000eJ\u0017\u0010\u001e\u001a\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0017¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020 2\b\u0010&\u001a\u0004\u0018\u00010%H\u0096\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+R(\u00102\u001a\u0004\u0018\u00010,2\b\u0010-\u001a\u0004\u0018\u00010,8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R(\u0010\f\u001a\u0004\u0018\u00010\b2\b\u0010-\u001a\u0004\u0018\u00010\b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u0010$R(\u00106\u001a\u0004\u0018\u00010\u00162\b\u0010-\u001a\u0004\u0018\u00010\u00168F@BX\u0086\u000e¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R(\u0010\u001a\u001a\u0004\u0018\u00010\b2\b\u0010-\u001a\u0004\u0018\u00010\b8F@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001a\u00104\u001a\u0004\b:\u0010$¨\u0006;"}, d2 = {"Le9/c$b;", "Le9/j1;", "Le9/i2;", "activityNavigator", "<init>", "(Le9/i2;)V", "Landroid/content/Context;", "context", "", "pattern", "M", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "dataPattern", "Q", "(Ljava/lang/String;)Le9/c$b;", "Landroid/util/AttributeSet;", "attrs", "Ll30/j0;", "x", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "packageName", "R", "Landroid/content/ComponentName;", "name", "O", "(Landroid/content/ComponentName;)Le9/c$b;", "action", "N", "Landroid/net/Uri;", "data", i.f21752m, "(Landroid/net/Uri;)Le9/c$b;", "", i.f21753n, "()Z", "toString", "()Ljava/lang/String;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroid/content/Intent;", "value", "h", "Landroid/content/Intent;", i.f21760u, "()Landroid/content/Intent;", "intent", "i", "Ljava/lang/String;", "K", "component", "Landroid/content/ComponentName;", "J", "()Landroid/content/ComponentName;", "I", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static class b extends C1840j1 {

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private Intent intent;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private String dataPattern;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC1837i2<? extends b> activityNavigator) {
            super(activityNavigator);
            s.i(activityNavigator, "activityNavigator");
        }

        private final String M(Context context, String pattern) {
            if (pattern == null) {
                return null;
            }
            String packageName = context.getPackageName();
            s.h(packageName, "getPackageName(...)");
            return r.P(pattern, "${applicationId}", packageName, false, 4, null);
        }

        @Override // kotlin.C1840j1
        public boolean H() {
            return false;
        }

        public final String I() {
            Intent intent = this.intent;
            if (intent != null) {
                return intent.getAction();
            }
            return null;
        }

        public final ComponentName J() {
            Intent intent = this.intent;
            if (intent != null) {
                return intent.getComponent();
            }
            return null;
        }

        /* JADX INFO: renamed from: K, reason: from getter */
        public final String getDataPattern() {
            return this.dataPattern;
        }

        /* JADX INFO: renamed from: L, reason: from getter */
        public final Intent getIntent() {
            return this.intent;
        }

        public final b N(String action) {
            if (this.intent == null) {
                this.intent = new Intent();
            }
            Intent intent = this.intent;
            s.f(intent);
            intent.setAction(action);
            return this;
        }

        public final b O(ComponentName name) {
            if (this.intent == null) {
                this.intent = new Intent();
            }
            Intent intent = this.intent;
            s.f(intent);
            intent.setComponent(name);
            return this;
        }

        public final b P(Uri data) {
            if (this.intent == null) {
                this.intent = new Intent();
            }
            Intent intent = this.intent;
            s.f(intent);
            intent.setData(data);
            return this;
        }

        public final b Q(String dataPattern) {
            this.dataPattern = dataPattern;
            return this;
        }

        public final b R(String packageName) {
            if (this.intent == null) {
                this.intent = new Intent();
            }
            Intent intent = this.intent;
            s.f(intent);
            intent.setPackage(packageName);
            return this;
        }

        @Override // kotlin.C1840j1
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (other != null && (other instanceof b) && super.equals(other)) {
                Intent intent = this.intent;
                if ((intent != null ? intent.filterEquals(((b) other).intent) : ((b) other).intent == null) && s.e(this.dataPattern, ((b) other).dataPattern)) {
                    return true;
                }
            }
            return false;
        }

        @Override // kotlin.C1840j1
        public int hashCode() {
            int iHashCode = super.hashCode() * 31;
            Intent intent = this.intent;
            int iFilterHashCode = (iHashCode + (intent != null ? intent.filterHashCode() : 0)) * 31;
            String str = this.dataPattern;
            return iFilterHashCode + (str != null ? str.hashCode() : 0);
        }

        @Override // kotlin.C1840j1
        public String toString() {
            ComponentName componentNameJ = J();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(super.toString());
            if (componentNameJ != null) {
                sb2.append(" class=");
                sb2.append(componentNameJ.getClassName());
            } else {
                String strI = I();
                if (strI != null) {
                    sb2.append(" action=");
                    sb2.append(strI);
                }
            }
            String string = sb2.toString();
            s.h(string, "toString(...)");
            return string;
        }

        @Override // kotlin.C1840j1
        public void x(Context context, AttributeSet attrs) {
            s.i(context, "context");
            s.i(attrs, "attrs");
            super.x(context, attrs);
            TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, C1857n2.f25194a);
            s.h(typedArrayObtainAttributes, "obtainAttributes(...)");
            R(M(context, typedArrayObtainAttributes.getString(C1857n2.f25199f)));
            String string = typedArrayObtainAttributes.getString(C1857n2.f25195b);
            if (string != null) {
                if (string.charAt(0) == '.') {
                    string = context.getPackageName() + string;
                }
                O(new ComponentName(context, string));
            }
            N(typedArrayObtainAttributes.getString(C1857n2.f25196c));
            String strM = M(context, typedArrayObtainAttributes.getString(C1857n2.f25197d));
            if (strM != null) {
                P(Uri.parse(strM));
            }
            Q(M(context, typedArrayObtainAttributes.getString(C1857n2.f25198e)));
            typedArrayObtainAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: e9.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActivityNavigator.android.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Le9/c$c;", "Le9/i2$a;", "", "flags", "I", "b", "()I", "Landroidx/core/app/d;", "activityOptions", "Landroidx/core/app/d;", "a", "()Landroidx/core/app/d;", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class C0358c implements AbstractC1837i2.a {
        public final d a() {
            throw null;
        }

        public final int b() {
            throw null;
        }
    }

    public C1810c(Context context) {
        Object next;
        s.i(context, "context");
        this.context = context;
        Iterator it = k.n(context, new l() { // from class: e9.b
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C1810c.r((Context) obj);
            }
        }).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((Context) next) instanceof Activity) {
                    break;
                }
            }
        }
        this.hostActivity = (Activity) next;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Context r(Context it) {
        s.i(it, "it");
        if (it instanceof ContextWrapper) {
            return ((ContextWrapper) it).getBaseContext();
        }
        return null;
    }

    @Override // kotlin.AbstractC1837i2
    public boolean o() {
        Activity activity = this.hostActivity;
        if (activity == null) {
            return false;
        }
        activity.finish();
        return true;
    }

    @Override // kotlin.AbstractC1837i2
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public b c() {
        return new b(this);
    }

    @Override // kotlin.AbstractC1837i2
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public C1840j1 f(b destination, Bundle args, C1886v1 navOptions, AbstractC1837i2.a navigatorExtras) {
        Intent intent;
        int intExtra;
        String strEncode;
        s.i(destination, "destination");
        if (destination.getIntent() == null) {
            throw new IllegalStateException(("Destination " + destination.n() + " does not have an Intent set.").toString());
        }
        Intent intent2 = new Intent(destination.getIntent());
        if (args != null) {
            intent2.putExtras(args);
            String dataPattern = destination.getDataPattern();
            if (dataPattern != null && dataPattern.length() != 0) {
                StringBuffer stringBuffer = new StringBuffer();
                Matcher matcher = Pattern.compile("\\{(.+?)\\}").matcher(dataPattern);
                while (matcher.find()) {
                    Bundle bundleA = ba.b.a(args);
                    String strGroup = matcher.group(1);
                    s.f(strGroup);
                    if (!ba.b.b(bundleA, strGroup)) {
                        throw new IllegalArgumentException(("Could not find " + strGroup + " in " + args + " to fill data pattern " + dataPattern).toString());
                    }
                    matcher.appendReplacement(stringBuffer, "");
                    C1896z c1896z = destination.j().get(strGroup);
                    AbstractC1895y1<Object> abstractC1895y1A = c1896z != null ? c1896z.a() : null;
                    if (abstractC1895y1A == null || (strEncode = abstractC1895y1A.i(abstractC1895y1A.a(args, strGroup))) == null) {
                        strEncode = Uri.encode(String.valueOf(args.get(strGroup)));
                    }
                    stringBuffer.append(strEncode);
                }
                matcher.appendTail(stringBuffer);
                intent2.setData(Uri.parse(stringBuffer.toString()));
            }
        }
        boolean z11 = navigatorExtras instanceof C0358c;
        if (z11) {
            intent2.addFlags(((C0358c) navigatorExtras).b());
        }
        if (this.hostActivity == null) {
            intent2.addFlags(268435456);
        }
        if (navOptions != null && navOptions.getSingleTop()) {
            intent2.addFlags(536870912);
        }
        Activity activity = this.hostActivity;
        if (activity != null && (intent = activity.getIntent()) != null && (intExtra = intent.getIntExtra("android-support-navigation:ActivityNavigator:current", 0)) != 0) {
            intent2.putExtra("android-support-navigation:ActivityNavigator:source", intExtra);
        }
        intent2.putExtra("android-support-navigation:ActivityNavigator:current", destination.n());
        Resources resources = this.context.getResources();
        if (navOptions != null) {
            int popEnterAnim = navOptions.getPopEnterAnim();
            int popExitAnim = navOptions.getPopExitAnim();
            if ((popEnterAnim <= 0 || !s.e(resources.getResourceTypeName(popEnterAnim), "animator")) && (popExitAnim <= 0 || !s.e(resources.getResourceTypeName(popExitAnim), "animator"))) {
                intent2.putExtra("android-support-navigation:ActivityNavigator:popEnterAnim", popEnterAnim);
                s.f(intent2.putExtra("android-support-navigation:ActivityNavigator:popExitAnim", popExitAnim));
            } else {
                Log.w("ActivityNavigator", "Activity destinations do not support Animator resource. Ignoring popEnter resource " + resources.getResourceName(popEnterAnim) + " and popExit resource " + resources.getResourceName(popExitAnim) + " when launching " + destination);
            }
        }
        if (z11) {
            ((C0358c) navigatorExtras).a();
            this.context.startActivity(intent2);
        } else {
            this.context.startActivity(intent2);
        }
        if (navOptions != null && this.hostActivity != null) {
            int enterAnim = navOptions.getEnterAnim();
            int exitAnim = navOptions.getExitAnim();
            if ((enterAnim > 0 && s.e(resources.getResourceTypeName(enterAnim), "animator")) || (exitAnim > 0 && s.e(resources.getResourceTypeName(exitAnim), "animator"))) {
                Log.w("ActivityNavigator", "Activity destinations do not support Animator resource. Ignoring enter resource " + resources.getResourceName(enterAnim) + " and exit resource " + resources.getResourceName(exitAnim) + "when launching " + destination);
            } else if (enterAnim >= 0 || exitAnim >= 0) {
                this.hostActivity.overridePendingTransition(f40.k.f(enterAnim, 0), f40.k.f(exitAnim, 0));
            }
        }
        return null;
    }
}
