package x4;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l6.u;
import v4.c1;
import v4.f3;
import v4.h4;
import v4.i4;
import v4.j1;
import v4.l1;
import v4.o3;
import v4.p3;
import v4.q3;
import v4.r0;
import v4.r1;
import v4.r3;
import v4.s1;
import v4.y2;

/* JADX INFO: compiled from: CanvasDrawScope.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0001]B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJG\u0010\u0017\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\b2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018JE\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\b2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJg\u0010%\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b%\u0010&Ji\u0010'\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b'\u0010(J\u001b\u0010)\u001a\u00020\u0019*\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b)\u0010*J]\u0010/\u001a\u00020.2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\b\u0010$\u001a\u0004\u0018\u00010#2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b/\u00100J]\u00101\u001a\u00020.2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\b\u0010$\u001a\u0004\u0018\u00010#2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b1\u00102JK\u00106\u001a\u00020.2\u0006\u0010\r\u001a\u00020\f2\u0006\u00103\u001a\u00020+2\u0006\u00105\u001a\u0002042\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b6\u00107JK\u00108\u001a\u00020.2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u00103\u001a\u00020+2\u0006\u00105\u001a\u0002042\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b8\u00109JC\u0010<\u001a\u00020.2\u0006\u0010;\u001a\u00020:2\u0006\u00103\u001a\u00020+2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b<\u0010=Jc\u0010D\u001a\u00020.2\u0006\u0010;\u001a\u00020:2\u0006\u0010?\u001a\u00020>2\u0006\u0010A\u001a\u00020@2\u0006\u0010B\u001a\u00020>2\u0006\u0010C\u001a\u00020@2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\bD\u0010EJS\u0010H\u001a\u00020.2\u0006\u0010\r\u001a\u00020\f2\u0006\u00103\u001a\u00020+2\u0006\u00105\u001a\u0002042\u0006\u0010G\u001a\u00020F2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\bH\u0010IJS\u0010J\u001a\u00020.2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u00103\u001a\u00020+2\u0006\u00105\u001a\u0002042\u0006\u0010G\u001a\u00020F2\u0006\u0010\u000e\u001a\u00020\b2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\bJ\u0010KJK\u0010N\u001a\u00020.2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010L\u001a\u00020\u000f2\u0006\u0010M\u001a\u00020+2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\bN\u0010OJc\u0010T\u001a\u00020.2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010P\u001a\u00020\u000f2\u0006\u0010Q\u001a\u00020\u000f2\u0006\u0010S\u001a\u00020R2\u0006\u00103\u001a\u00020+2\u0006\u00105\u001a\u0002042\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\bT\u0010UJC\u0010X\u001a\u00020.2\u0006\u0010W\u001a\u00020V2\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\bX\u0010YJC\u0010Z\u001a\u00020.2\u0006\u0010W\u001a\u00020V2\u0006\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\bZ\u0010[R \u0010b\u001a\u00020\\8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b]\u0010^\u0012\u0004\ba\u0010\u0003\u001a\u0004\b_\u0010`R\u001a\u0010h\u001a\u00020c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR\u0018\u0010k\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0018\u0010l\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010jR\u0014\u0010p\u001a\u00020m8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bn\u0010oR\u0014\u0010s\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bq\u0010rR\u0014\u0010u\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bt\u0010r¨\u0006v"}, d2 = {"Lx4/a;", "Lx4/f;", "<init>", "()V", "Lv4/o3;", "G", "()Lv4/o3;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "Lx4/g;", "drawStyle", "M", "(Lx4/g;)Lv4/o3;", "Lv4/j1;", "brush", "style", "", "alpha", "Lv4/s1;", "colorFilter", "Lv4/c1;", "blendMode", "Lv4/y2;", "filterQuality", "h", "(Lv4/j1;Lx4/g;FLv4/s1;II)Lv4/o3;", "Lv4/r1;", "color", "d", "(JLx4/g;FLv4/s1;II)Lv4/o3;", "strokeWidth", "miter", "Lv4/h4;", "cap", "Lv4/i4;", "join", "Lv4/r3;", "pathEffect", "o", "(JFFIILv4/r3;FLv4/s1;II)Lv4/o3;", "u", "(Lv4/j1;FFIILv4/r3;FLv4/s1;II)Lv4/o3;", "F", "(JF)J", "Lu4/e;", "start", "end", "Ll30/j0;", "S1", "(Lv4/j1;JJFILv4/r3;FLv4/s1;I)V", "z1", "(JJJFILv4/r3;FLv4/s1;I)V", "topLeft", "Lu4/k;", "size", "L0", "(Lv4/j1;JJFLx4/g;Lv4/s1;I)V", "o0", "(JJJFLx4/g;Lv4/s1;I)V", "Lv4/f3;", "image", "S0", "(Lv4/f3;JFLx4/g;Lv4/s1;I)V", "Ll6/o;", "srcOffset", "Ll6/s;", "srcSize", "dstOffset", "dstSize", "V1", "(Lv4/f3;JJJJFLx4/g;Lv4/s1;II)V", "Lu4/a;", "cornerRadius", "O", "(Lv4/j1;JJJFLx4/g;Lv4/s1;I)V", "e0", "(JJJJLx4/g;FLv4/s1;I)V", "radius", "center", "z0", "(JFJFLx4/g;Lv4/s1;I)V", "startAngle", "sweepAngle", "", "useCenter", "t1", "(JFFZJJFLx4/g;Lv4/s1;I)V", "Lv4/q3;", "path", "l2", "(Lv4/q3;JFLx4/g;Lv4/s1;I)V", "I0", "(Lv4/q3;Lv4/j1;FLx4/g;Lv4/s1;I)V", "Lx4/a$a;", "a", "Lx4/a$a;", "C", "()Lx4/a$a;", "getDrawParams$annotations", "drawParams", "Lx4/d;", "b", "Lx4/d;", "Q1", "()Lx4/d;", "drawContext", "c", "Lv4/o3;", "fillPaint", "strokePaint", "Ll6/u;", "getLayoutDirection", "()Ll6/u;", "layoutDirection", "getDensity", "()F", "density", "N1", "fontScale", "ui-graphics"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final DrawParams drawParams = new DrawParams(null, null, null, 0, 15, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final d drawContext = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private o3 fillPaint;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private o3 strokePaint;

    /* JADX INFO: renamed from: x4.a$a, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: CanvasDrawScope.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u001e\u001a\u0004\b\u001f\u0010\r\"\u0004\b \u0010!R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\"\u001a\u0004\b#\u0010\u000f\"\u0004\b$\u0010%R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010&\u001a\u0004\b'\u0010\u0011\"\u0004\b(\u0010)R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010*\u001a\u0004\b+\u0010\u0013\"\u0004\b,\u0010-¨\u0006."}, d2 = {"Lx4/a$a;", "", "Ll6/e;", "density", "Ll6/u;", "layoutDirection", "Lv4/l1;", "canvas", "Lu4/k;", "size", "<init>", "(Ll6/e;Ll6/u;Lv4/l1;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "()Ll6/e;", "b", "()Ll6/u;", "c", "()Lv4/l1;", "d", "()J", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ll6/e;", "f", "j", "(Ll6/e;)V", "Ll6/u;", "g", "k", "(Ll6/u;)V", "Lv4/l1;", "e", "i", "(Lv4/l1;)V", "J", "h", "l", "(J)V", "ui-graphics"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class DrawParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private l6.e density;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private u layoutDirection;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private l1 canvas;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private long size;

        public /* synthetic */ DrawParams(l6.e eVar, u uVar, l1 l1Var, long j11, DefaultConstructorMarker defaultConstructorMarker) {
            this(eVar, uVar, l1Var, j11);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final l6.e getDensity() {
            return this.density;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final u getLayoutDirection() {
            return this.layoutDirection;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final l1 getCanvas() {
            return this.canvas;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final long getSize() {
            return this.size;
        }

        public final l1 e() {
            return this.canvas;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DrawParams)) {
                return false;
            }
            DrawParams drawParams = (DrawParams) other;
            return s.e(this.density, drawParams.density) && this.layoutDirection == drawParams.layoutDirection && s.e(this.canvas, drawParams.canvas) && u4.k.f(this.size, drawParams.size);
        }

        public final l6.e f() {
            return this.density;
        }

        public final u g() {
            return this.layoutDirection;
        }

        public final long h() {
            return this.size;
        }

        public int hashCode() {
            return (((((this.density.hashCode() * 31) + this.layoutDirection.hashCode()) * 31) + this.canvas.hashCode()) * 31) + u4.k.j(this.size);
        }

        public final void i(l1 l1Var) {
            this.canvas = l1Var;
        }

        public final void j(l6.e eVar) {
            this.density = eVar;
        }

        public final void k(u uVar) {
            this.layoutDirection = uVar;
        }

        public final void l(long j11) {
            this.size = j11;
        }

        public String toString() {
            return "DrawParams(density=" + this.density + ", layoutDirection=" + this.layoutDirection + ", canvas=" + this.canvas + ", size=" + ((Object) u4.k.m(this.size)) + ')';
        }

        private DrawParams(l6.e eVar, u uVar, l1 l1Var, long j11) {
            this.density = eVar;
            this.layoutDirection = uVar;
            this.canvas = l1Var;
            this.size = j11;
        }

        public /* synthetic */ DrawParams(l6.e eVar, u uVar, l1 l1Var, long j11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? e.a() : eVar, (i11 & 2) != 0 ? u.Ltr : uVar, (i11 & 4) != 0 ? i.f85797a : l1Var, (i11 & 8) != 0 ? u4.k.INSTANCE.b() : j11, null);
        }
    }

    /* JADX INFO: compiled from: CanvasDrawScope.kt */
    @Metadata(d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R$\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00108V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00178V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010!\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u001c8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010&\u001a\u00020\"2\u0006\u0010\u0011\u001a\u00020\"8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b\t\u0010%¨\u0006'"}, d2 = {"x4/a$b", "Lx4/d;", "Lx4/h;", "a", "Lx4/h;", "d", "()Lx4/h;", "transform", "Ly4/c;", "b", "Ly4/c;", "h", "()Ly4/c;", "f", "(Ly4/c;)V", "graphicsLayer", "Lv4/l1;", "value", "e", "()Lv4/l1;", "i", "(Lv4/l1;)V", "canvas", "Lu4/k;", "()J", "g", "(J)V", "size", "Ll6/u;", "getLayoutDirection", "()Ll6/u;", "c", "(Ll6/u;)V", "layoutDirection", "Ll6/e;", "getDensity", "()Ll6/e;", "(Ll6/e;)V", "density", "ui-graphics"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final h transform = x4.b.b(this);

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private y4.c graphicsLayer;

        b() {
        }

        @Override // x4.d
        public long a() {
            return a.this.getDrawParams().h();
        }

        @Override // x4.d
        public void b(l6.e eVar) {
            a.this.getDrawParams().j(eVar);
        }

        @Override // x4.d
        public void c(u uVar) {
            a.this.getDrawParams().k(uVar);
        }

        @Override // x4.d
        /* JADX INFO: renamed from: d, reason: from getter */
        public h getTransform() {
            return this.transform;
        }

        @Override // x4.d
        public l1 e() {
            return a.this.getDrawParams().e();
        }

        @Override // x4.d
        public void f(y4.c cVar) {
            this.graphicsLayer = cVar;
        }

        @Override // x4.d
        public void g(long j11) {
            a.this.getDrawParams().l(j11);
        }

        @Override // x4.d
        public l6.e getDensity() {
            return a.this.getDrawParams().f();
        }

        @Override // x4.d
        public u getLayoutDirection() {
            return a.this.getDrawParams().g();
        }

        @Override // x4.d
        /* JADX INFO: renamed from: h, reason: from getter */
        public y4.c getGraphicsLayer() {
            return this.graphicsLayer;
        }

        @Override // x4.d
        public void i(l1 l1Var) {
            a.this.getDrawParams().i(l1Var);
        }
    }

    private final long F(long j11, float f11) {
        return f11 == 1.0f ? j11 : r1.n(j11, r1.q(j11) * f11, 0.0f, 0.0f, 0.0f, 14, null);
    }

    private final o3 G() {
        o3 o3Var = this.fillPaint;
        if (o3Var != null) {
            return o3Var;
        }
        o3 o3VarA = r0.a();
        o3VarA.v(p3.INSTANCE.a());
        this.fillPaint = o3VarA;
        return o3VarA;
    }

    private final o3 H() {
        o3 o3Var = this.strokePaint;
        if (o3Var != null) {
            return o3Var;
        }
        o3 o3VarA = r0.a();
        o3VarA.v(p3.INSTANCE.b());
        this.strokePaint = o3VarA;
        return o3VarA;
    }

    private final o3 M(g drawStyle) {
        if (s.e(drawStyle, j.f85798b)) {
            return G();
        }
        if (!(drawStyle instanceof Stroke)) {
            throw new NoWhenBranchMatchedException();
        }
        o3 o3VarH = H();
        Stroke kVar = (Stroke) drawStyle;
        if (o3VarH.x() != kVar.getWidth()) {
            o3VarH.w(kVar.getWidth());
        }
        if (!h4.e(o3VarH.j(), kVar.getCap())) {
            o3VarH.h(kVar.getCap());
        }
        if (o3VarH.p() != kVar.getMiter()) {
            o3VarH.t(kVar.getMiter());
        }
        if (!i4.e(o3VarH.o(), kVar.getJoin())) {
            o3VarH.k(kVar.getJoin());
        }
        if (!s.e(o3VarH.getPathEffect(), kVar.getPathEffect())) {
            o3VarH.n(kVar.getPathEffect());
        }
        return o3VarH;
    }

    private final o3 d(long color, g style, float alpha, s1 colorFilter, int blendMode, int filterQuality) {
        o3 o3VarM = M(style);
        long jF = F(color, alpha);
        if (!r1.p(o3VarM.d(), jF)) {
            o3VarM.l(jF);
        }
        if (o3VarM.getInternalShader() != null) {
            o3VarM.r(null);
        }
        if (!s.e(o3VarM.getInternalColorFilter(), colorFilter)) {
            o3VarM.f(colorFilter);
        }
        if (!c1.E(o3VarM.get_blendMode(), blendMode)) {
            o3VarM.c(blendMode);
        }
        if (!y2.d(o3VarM.u(), filterQuality)) {
            o3VarM.i(filterQuality);
        }
        return o3VarM;
    }

    static /* synthetic */ o3 e(a aVar, long j11, g gVar, float f11, s1 s1Var, int i11, int i12, int i13, Object obj) {
        return aVar.d(j11, gVar, f11, s1Var, i11, (i13 & 32) != 0 ? f.INSTANCE.b() : i12);
    }

    private final o3 h(j1 brush, g style, float alpha, s1 colorFilter, int blendMode, int filterQuality) {
        o3 o3VarM = M(style);
        if (brush != null) {
            brush.a(a(), o3VarM, alpha);
        } else {
            if (o3VarM.getInternalShader() != null) {
                o3VarM.r(null);
            }
            long jD = o3VarM.d();
            r1.Companion companion = r1.INSTANCE;
            if (!r1.p(jD, companion.a())) {
                o3VarM.l(companion.a());
            }
            if (o3VarM.a() != alpha) {
                o3VarM.g(alpha);
            }
        }
        if (!s.e(o3VarM.getInternalColorFilter(), colorFilter)) {
            o3VarM.f(colorFilter);
        }
        if (!c1.E(o3VarM.get_blendMode(), blendMode)) {
            o3VarM.c(blendMode);
        }
        if (!y2.d(o3VarM.u(), filterQuality)) {
            o3VarM.i(filterQuality);
        }
        return o3VarM;
    }

    static /* synthetic */ o3 l(a aVar, j1 j1Var, g gVar, float f11, s1 s1Var, int i11, int i12, int i13, Object obj) {
        if ((i13 & 32) != 0) {
            i12 = f.INSTANCE.b();
        }
        return aVar.h(j1Var, gVar, f11, s1Var, i11, i12);
    }

    private final o3 o(long color, float strokeWidth, float miter, int cap, int join, r3 pathEffect, float alpha, s1 colorFilter, int blendMode, int filterQuality) {
        o3 o3VarH = H();
        long jF = F(color, alpha);
        if (!r1.p(o3VarH.d(), jF)) {
            o3VarH.l(jF);
        }
        if (o3VarH.getInternalShader() != null) {
            o3VarH.r(null);
        }
        if (!s.e(o3VarH.getInternalColorFilter(), colorFilter)) {
            o3VarH.f(colorFilter);
        }
        if (!c1.E(o3VarH.get_blendMode(), blendMode)) {
            o3VarH.c(blendMode);
        }
        if (o3VarH.x() != strokeWidth) {
            o3VarH.w(strokeWidth);
        }
        if (o3VarH.p() != miter) {
            o3VarH.t(miter);
        }
        if (!h4.e(o3VarH.j(), cap)) {
            o3VarH.h(cap);
        }
        if (!i4.e(o3VarH.o(), join)) {
            o3VarH.k(join);
        }
        if (!s.e(o3VarH.getPathEffect(), pathEffect)) {
            o3VarH.n(pathEffect);
        }
        if (!y2.d(o3VarH.u(), filterQuality)) {
            o3VarH.i(filterQuality);
        }
        return o3VarH;
    }

    static /* synthetic */ o3 s(a aVar, long j11, float f11, float f12, int i11, int i12, r3 r3Var, float f13, s1 s1Var, int i13, int i14, int i15, Object obj) {
        return aVar.o(j11, f11, f12, i11, i12, r3Var, f13, s1Var, i13, (i15 & 512) != 0 ? f.INSTANCE.b() : i14);
    }

    private final o3 u(j1 brush, float strokeWidth, float miter, int cap, int join, r3 pathEffect, float alpha, s1 colorFilter, int blendMode, int filterQuality) {
        o3 o3VarH = H();
        if (brush != null) {
            brush.a(a(), o3VarH, alpha);
        } else if (o3VarH.a() != alpha) {
            o3VarH.g(alpha);
        }
        if (!s.e(o3VarH.getInternalColorFilter(), colorFilter)) {
            o3VarH.f(colorFilter);
        }
        if (!c1.E(o3VarH.get_blendMode(), blendMode)) {
            o3VarH.c(blendMode);
        }
        if (o3VarH.x() != strokeWidth) {
            o3VarH.w(strokeWidth);
        }
        if (o3VarH.p() != miter) {
            o3VarH.t(miter);
        }
        if (!h4.e(o3VarH.j(), cap)) {
            o3VarH.h(cap);
        }
        if (!i4.e(o3VarH.o(), join)) {
            o3VarH.k(join);
        }
        if (!s.e(o3VarH.getPathEffect(), pathEffect)) {
            o3VarH.n(pathEffect);
        }
        if (!y2.d(o3VarH.u(), filterQuality)) {
            o3VarH.i(filterQuality);
        }
        return o3VarH;
    }

    static /* synthetic */ o3 v(a aVar, j1 j1Var, float f11, float f12, int i11, int i12, r3 r3Var, float f13, s1 s1Var, int i13, int i14, int i15, Object obj) {
        return aVar.u(j1Var, f11, f12, i11, i12, r3Var, f13, s1Var, i13, (i15 & 512) != 0 ? f.INSTANCE.b() : i14);
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final DrawParams getDrawParams() {
        return this.drawParams;
    }

    @Override // x4.f
    public void I0(q3 path, j1 brush, float alpha, g style, s1 colorFilter, int blendMode) {
        this.drawParams.e().i(path, l(this, brush, style, alpha, colorFilter, blendMode, 0, 32, null));
    }

    @Override // x4.f
    public void L0(j1 brush, long topLeft, long size, float alpha, g style, s1 colorFilter, int blendMode) {
        int i11 = (int) (topLeft >> 32);
        int i12 = (int) (topLeft & 4294967295L);
        this.drawParams.e().y(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat(i11) + Float.intBitsToFloat((int) (size >> 32)), Float.intBitsToFloat(i12) + Float.intBitsToFloat((int) (size & 4294967295L)), l(this, brush, style, alpha, colorFilter, blendMode, 0, 32, null));
    }

    @Override // l6.m
    /* JADX INFO: renamed from: N1 */
    public float getFontScale() {
        return this.drawParams.f().getFontScale();
    }

    @Override // x4.f
    public void O(j1 brush, long topLeft, long size, long cornerRadius, float alpha, g style, s1 colorFilter, int blendMode) {
        int i11 = (int) (topLeft >> 32);
        int i12 = (int) (topLeft & 4294967295L);
        this.drawParams.e().v(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat(i11) + Float.intBitsToFloat((int) (size >> 32)), Float.intBitsToFloat(i12) + Float.intBitsToFloat((int) (size & 4294967295L)), Float.intBitsToFloat((int) (cornerRadius >> 32)), Float.intBitsToFloat((int) (cornerRadius & 4294967295L)), l(this, brush, style, alpha, colorFilter, blendMode, 0, 32, null));
    }

    @Override // x4.f
    /* JADX INFO: renamed from: Q1, reason: from getter */
    public d getDrawContext() {
        return this.drawContext;
    }

    @Override // x4.f
    public void S0(f3 image, long topLeft, float alpha, g style, s1 colorFilter, int blendMode) {
        this.drawParams.e().r(image, topLeft, l(this, null, style, alpha, colorFilter, blendMode, 0, 32, null));
    }

    @Override // x4.f
    public void S1(j1 brush, long start, long end, float strokeWidth, int cap, r3 pathEffect, float alpha, s1 colorFilter, int blendMode) {
        this.drawParams.e().u(start, end, v(this, brush, strokeWidth, 4.0f, cap, i4.INSTANCE.b(), pathEffect, alpha, colorFilter, blendMode, 0, 512, null));
    }

    @Override // x4.f
    public void V1(f3 image, long srcOffset, long srcSize, long dstOffset, long dstSize, float alpha, g style, s1 colorFilter, int blendMode, int filterQuality) {
        this.drawParams.e().g(image, srcOffset, srcSize, dstOffset, dstSize, h(null, style, alpha, colorFilter, blendMode, filterQuality));
    }

    @Override // x4.f
    public void e0(long color, long topLeft, long size, long cornerRadius, g style, float alpha, s1 colorFilter, int blendMode) {
        int i11 = (int) (topLeft >> 32);
        int i12 = (int) (topLeft & 4294967295L);
        this.drawParams.e().v(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat(i11) + Float.intBitsToFloat((int) (size >> 32)), Float.intBitsToFloat(i12) + Float.intBitsToFloat((int) (size & 4294967295L)), Float.intBitsToFloat((int) (cornerRadius >> 32)), Float.intBitsToFloat((int) (cornerRadius & 4294967295L)), e(this, color, style, alpha, colorFilter, blendMode, 0, 32, null));
    }

    @Override // l6.e
    public float getDensity() {
        return this.drawParams.f().getDensity();
    }

    @Override // x4.f
    public u getLayoutDirection() {
        return this.drawParams.g();
    }

    @Override // x4.f
    public void l2(q3 path, long color, float alpha, g style, s1 colorFilter, int blendMode) {
        this.drawParams.e().i(path, e(this, color, style, alpha, colorFilter, blendMode, 0, 32, null));
    }

    @Override // x4.f
    public void o0(long color, long topLeft, long size, float alpha, g style, s1 colorFilter, int blendMode) {
        int i11 = (int) (topLeft >> 32);
        int i12 = (int) (topLeft & 4294967295L);
        this.drawParams.e().y(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat(i11) + Float.intBitsToFloat((int) (size >> 32)), Float.intBitsToFloat(i12) + Float.intBitsToFloat((int) (size & 4294967295L)), e(this, color, style, alpha, colorFilter, blendMode, 0, 32, null));
    }

    @Override // x4.f
    public void t1(long color, float startAngle, float sweepAngle, boolean useCenter, long topLeft, long size, float alpha, g style, s1 colorFilter, int blendMode) {
        int i11 = (int) (topLeft >> 32);
        int i12 = (int) (topLeft & 4294967295L);
        this.drawParams.e().m(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat(i11) + Float.intBitsToFloat((int) (size >> 32)), Float.intBitsToFloat(i12) + Float.intBitsToFloat((int) (size & 4294967295L)), startAngle, sweepAngle, useCenter, e(this, color, style, alpha, colorFilter, blendMode, 0, 32, null));
    }

    @Override // x4.f
    public void z0(long color, float radius, long center, float alpha, g style, s1 colorFilter, int blendMode) {
        this.drawParams.e().w(center, radius, e(this, color, style, alpha, colorFilter, blendMode, 0, 32, null));
    }

    @Override // x4.f
    public void z1(long color, long start, long end, float strokeWidth, int cap, r3 pathEffect, float alpha, s1 colorFilter, int blendMode) {
        this.drawParams.e().u(start, end, s(this, color, strokeWidth, 4.0f, cap, i4.INSTANCE.b(), pathEffect, alpha, colorFilter, blendMode, 0, 512, null));
    }
}
