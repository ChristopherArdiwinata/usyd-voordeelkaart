package te0;

import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.appcompat.app.b;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import nl.kruidvat.customer.ui.view.NormalTextView;
import te0.b;

/* JADX INFO: compiled from: ClickableAlertDialog.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lte0/b;", "", "a", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: te0.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ClickableAlertDialog.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\u000f\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lte0/b$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", OTUXParamsKeys.OT_UX_TITLE, "message", "", "start", "end", "Lkotlin/Function0;", "Ll30/j0;", "onMessageClick", "b", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;IILz30/a;)V", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {

        /* JADX INFO: renamed from: te0.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ClickableAlertDialog.kt */
        @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"te0/b$a$a", "Landroid/text/style/ClickableSpan;", "Landroid/view/View;", "view", "Ll30/j0;", "onClick", "(Landroid/view/View;)V", "Landroid/text/TextPaint;", "tp", "updateDrawState", "(Landroid/text/TextPaint;)V", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C1106a extends ClickableSpan {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.appcompat.app.b f73685a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ z30.a<j0> f73686b;

            C1106a(androidx.appcompat.app.b bVar, z30.a<j0> aVar) {
                this.f73685a = bVar;
                this.f73686b = aVar;
            }

            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
                s.i(view, "view");
                this.f73685a.dismiss();
                z30.a<j0> aVar = this.f73686b;
                if (aVar != null) {
                    aVar.invoke();
                }
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint tp2) {
                s.i(tp2, "tp");
                super.updateDrawState(tp2);
                tp2.setUnderlineText(true);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
        }

        public final void b(Context context, String title, String message, int start, int end, z30.a<j0> onMessageClick) {
            s.i(title, "title");
            s.i(message, "message");
            if (context != null) {
                NormalTextView normalTextView = new NormalTextView(context);
                normalTextView.setTextAppearance(nl.kruidvat.voordeelkaart.R.style.normalText);
                normalTextView.setPadding(80, 80, 80, 80);
                androidx.appcompat.app.b bVarA = new b.a(context, nl.kruidvat.voordeelkaart.R.style.AlertDialogStyle).r(normalTextView).q(title).d(false).f(nl.kruidvat.voordeelkaart.R.mipmap.ic_launcher).n("Ok", new DialogInterface.OnClickListener() { // from class: te0.a
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        b.Companion.c(dialogInterface, i11);
                    }
                }).a();
                s.h(bVarA, "create(...)");
                C1106a c1106a = new C1106a(bVarA, onMessageClick);
                SpannableString spannableString = new SpannableString(message);
                try {
                    spannableString.setSpan(c1106a, start, end, 33);
                    normalTextView.setMovementMethod(LinkMovementMethod.getInstance());
                    normalTextView.setText(spannableString);
                } catch (Exception unused) {
                    normalTextView.setText(spannableString);
                }
                bVarA.show();
            }
        }

        private Companion() {
        }
    }
}
