package u;

import android.graphics.drawable.Drawable;
import ao.h;
import com.adyen.threeds2.R;
import com.bumptech.glide.load.engine.GlideException;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J9\u0010\u000b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJA\u0010\u0010\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"com/onetrust/otpublishers/headless/UI/extensions/ImageViewKt$loadImage$requestListener$1", "Lao/h;", "Landroid/graphics/drawable/Drawable;", "Lcom/bumptech/glide/load/engine/GlideException;", "e", "", "model", "Lbo/h;", "target", "", "isFirstResource", "a", "(Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;Lbo/h;Z)Z", "resource", "Ljn/a;", "dataSource", "onResourceReady", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Object;Lbo/h;Ljn/a;Z)Z", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements h<Drawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f74289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f74290b;

    public a(String str, String str2) {
        this.f74289a = str;
        this.f74290b = str2;
    }

    @Override // ao.h
    public boolean a(GlideException e11, Object model, bo.h<Drawable> target, boolean isFirstResource) {
        s.i(model, "model");
        s.i(target, "target");
        OTLogger.a(3, this.f74289a, "Logo shown for Banner failed for url " + this.f74290b);
        return false;
    }

    @Override // ao.h
    public boolean j(Drawable drawable, Object model, bo.h<Drawable> target, jn.a dataSource, boolean z11) {
        s.i(model, "model");
        s.i(target, "target");
        s.i(dataSource, "dataSource");
        OTLogger.a(3, this.f74289a, "Logo shown for Banner for url " + this.f74290b);
        return false;
    }
}
