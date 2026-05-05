package o3;

import android.content.Context;
import android.os.LocaleList;
import android.text.TextUtils;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: PlatformSelectionBehaviors.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lo3/c2;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lo3/k0;", "selectedTextType", "Landroid/view/textclassifier/TextClassifier;", "a", "(Landroid/content/Context;Lo3/k0;)Landroid/view/textclassifier/TextClassifier;", "Le6/e;", "localeList", "Landroid/os/LocaleList;", "c", "(Le6/e;)Landroid/os/LocaleList;", "Landroid/view/textclassifier/TextClassification;", "", "b", "(Landroid/view/textclassifier/TextClassification;)Z", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c2 f55710a = new c2();

    /* JADX INFO: compiled from: PlatformSelectionBehaviors.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f55711a;

        static {
            int[] iArr = new int[k0.values().length];
            try {
                iArr[k0.EditableText.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[k0.StaticText.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f55711a = iArr;
        }
    }

    private c2() {
    }

    public final TextClassifier a(Context context, k0 selectedTextType) {
        String str;
        TextClassificationManager textClassificationManagerA = b2.a(context.getSystemService(a2.a()));
        int i11 = a.f55711a[selectedTextType.ordinal()];
        if (i11 == 1) {
            str = "edittext";
        } else {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            str = "textview";
        }
        z1.a();
        return textClassificationManagerA.createTextClassificationSession(y1.a(context.getPackageName(), str).build());
    }

    public final boolean b(TextClassification textClassification) {
        if (textClassification.getIcon() == null && TextUtils.isEmpty(textClassification.getLabel())) {
            return false;
        }
        return (textClassification.getIntent() == null && textClassification.getOnClickListener() == null) ? false : true;
    }

    public final LocaleList c(e6.LocaleList localeList) {
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(localeList, 10));
        Iterator<e6.d> it = localeList.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getPlatformLocale());
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        return new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length));
    }
}
