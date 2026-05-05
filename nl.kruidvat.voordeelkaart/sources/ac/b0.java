package ac;

import ac.u;
import android.content.res.AssetFileDescriptor;
import android.graphics.ImageDecoder;
import android.os.Build;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import com.adyen.threeds2.R;
import java.util.concurrent.Callable;
import jf0.f0;
import kotlin.Metadata;
import lc.Options;

/* JADX INFO: compiled from: StaticImageDecoder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lac/u;", "Llc/m;", "options", "", "animated", "Landroid/graphics/ImageDecoder$Source;", "b", "(Lac/u;Llc/m;Z)Landroid/graphics/ImageDecoder$Source;", "coil-core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b0 {
    public static final ImageDecoder.Source b(u uVar, Options options, boolean z11) {
        f0 f0VarZ1;
        if (uVar.getFileSystem() == jf0.k.f42064b && (f0VarZ1 = uVar.z1()) != null) {
            return ImageDecoder.createSource(f0VarZ1.toFile());
        }
        u.a aVarI = uVar.i();
        if (aVarI instanceof a) {
            return ImageDecoder.createSource(options.getContext().getAssets(), ((a) aVarI).getFilePath());
        }
        if ((aVarI instanceof g) && Build.VERSION.SDK_INT >= 29) {
            try {
                final AssetFileDescriptor assetFileDescriptor = ((g) aVarI).getAssetFileDescriptor();
                Os.lseek(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), OsConstants.SEEK_SET);
                return ImageDecoder.createSource((Callable<AssetFileDescriptor>) new Callable() { // from class: ac.a0
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return b0.c(assetFileDescriptor);
                    }
                });
            } catch (ErrnoException unused) {
                return null;
            }
        }
        if (aVarI instanceof w) {
            w wVar = (w) aVarI;
            if (kotlin.jvm.internal.s.e(wVar.getPackageName(), options.getContext().getPackageName())) {
                return ImageDecoder.createSource(options.getContext().getResources(), wVar.getResId());
            }
        }
        if (!(aVarI instanceof f)) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 30 || !z11 || ((f) aVarI).getByteBuffer().isDirect()) {
            return ImageDecoder.createSource(((f) aVarI).getByteBuffer());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AssetFileDescriptor c(AssetFileDescriptor assetFileDescriptor) {
        return assetFileDescriptor;
    }
}
