package x5;

import b6.FontWeight;
import b6.a0;
import b6.z;
import com.adyen.threeds2.R;
import e6.LocaleList;
import e6.d;
import i6.LineHeightStyle;
import i6.TextGeometricTransform;
import i6.TextIndent;
import i6.a;
import i6.e;
import i6.j;
import i6.k;
import i6.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import l6.w;
import l6.y;
import u4.e;
import v4.Shadow;
import v4.r1;
import x5.e;
import x5.l;
import x5.z3;

/* JADX INFO: compiled from: Savers.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Ö\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aK\u0010\t\u001a\u00020\b\"\u0014\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0000\"\u0004\b\u0001\u0010\u0002\"\u0004\b\u0002\u0010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u001a]\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000f\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0003*\u00020\b2\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u000b2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u00000\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a!\u0010\u0012\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00012\b\u0010\u0004\u001a\u0004\u0018\u00018\u0000H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\"&\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\b0\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\".\u0010\u001d\u001a\u001c\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u001b0\u001a\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0016\".\u0010!\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u001b\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u0012\u0004\b\u001f\u0010 \" \u0010$\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0016\"&\u0010(\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\f\n\u0004\b&\u0010\u0016\u0012\u0004\b'\u0010 \" \u0010+\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010\u0016\" \u0010.\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0016\"&\u00102\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\b0\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b0\u0010\u0016\u001a\u0004\b1\u0010\u0018\"&\u00106\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\b0\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b4\u0010\u0016\u001a\u0004\b5\u0010\u0018\"&\u0010:\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\b0\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b8\u0010\u0016\u001a\u0004\b9\u0010\u0018\" \u0010=\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010\u0016\" \u0010@\u001a\u000e\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010\u0016\" \u0010C\u001a\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010\u0016\" \u0010F\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010\u0016\" \u0010I\u001a\u000e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010\u0016\" \u0010L\u001a\u000e\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010\u0016\" \u0010O\u001a\u000e\u0012\u0004\u0012\u00020M\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010\u0016\" \u0010S\u001a\u000e\u0012\u0004\u0012\u00020P\u0012\u0004\u0012\u00020\b0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010R\" \u0010V\u001a\u000e\u0012\u0004\u0012\u00020T\u0012\u0004\u0012\u00020\b0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010R\" \u0010Y\u001a\u000e\u0012\u0004\u0012\u00020W\u0012\u0004\u0012\u00020\b0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010R\" \u0010\\\u001a\u000e\u0012\u0004\u0012\u00020Z\u0012\u0004\u0012\u00020\b0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010R\"&\u0010`\u001a\u000e\u0012\u0004\u0012\u00020]\u0012\u0004\u0012\u00020\b0\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b^\u0010\u0016\u001a\u0004\b_\u0010\u0018\"&\u0010d\u001a\u000e\u0012\u0004\u0012\u00020a\u0012\u0004\u0012\u00020\b0\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\bb\u0010\u0016\u001a\u0004\bc\u0010\u0018\" \u0010g\u001a\u000e\u0012\u0004\u0012\u00020e\u0012\u0004\u0012\u00020\b0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010R\"&\u0010l\u001a\u000e\u0012\u0004\u0012\u00020h\u0012\u0004\u0012\u00020\b0\u000f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bi\u0010R\u001a\u0004\bj\u0010k\" \u0010o\u001a\u000e\u0012\u0004\u0012\u00020m\u0012\u0004\u0012\u00020\b0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010R\" \u0010r\u001a\u000e\u0012\u0004\u0012\u00020p\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010\u0016\" \u0010u\u001a\u000e\u0012\u0004\u0012\u00020s\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010\u0016\" \u0010x\u001a\u000e\u0012\u0004\u0012\u00020v\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010\u0016\" \u0010{\u001a\u000e\u0012\u0004\u0012\u00020y\u0012\u0004\u0012\u00020\b0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010R\" \u0010~\u001a\u000e\u0012\u0004\u0012\u00020|\u0012\u0004\u0012\u00020\b0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010R\"\"\u0010\u0081\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u007f\u0012\u0004\u0012\u00020\b0\u000f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010R\"(\u0010\u0085\u0001\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\b0\u0000*\u00030\u0082\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"(\u0010\u0085\u0001\u001a\u000e\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020\b0\u0000*\u00030\u0086\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"(\u0010\u0085\u0001\u001a\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020\b0\u0000*\u00030\u0089\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"(\u0010\u0085\u0001\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020\b0\u0000*\u00030\u008c\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"(\u0010\u0085\u0001\u001a\u000e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020\b0\u0000*\u00030\u008f\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"(\u0010\u0085\u0001\u001a\u000e\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00020\b0\u0000*\u00030\u0092\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"(\u0010\u0085\u0001\u001a\u000e\u0012\u0004\u0012\u00020M\u0012\u0004\u0012\u00020\b0\u0000*\u00030\u0095\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"(\u0010\u0085\u0001\u001a\u000e\u0012\u0004\u0012\u00020P\u0012\u0004\u0012\u00020\b0\u0000*\u00030\u0098\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"(\u0010\u0085\u0001\u001a\u000e\u0012\u0004\u0012\u00020T\u0012\u0004\u0012\u00020\b0\u0000*\u00030\u009b\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"(\u0010\u0085\u0001\u001a\u000e\u0012\u0004\u0012\u00020W\u0012\u0004\u0012\u00020\b0\u0000*\u00030\u009e\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u009f\u0001\u0010 \u0001\"(\u0010\u0085\u0001\u001a\u000e\u0012\u0004\u0012\u00020Z\u0012\u0004\u0012\u00020\b0\u0000*\u00030¡\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b¢\u0001\u0010£\u0001\"(\u0010\u0085\u0001\u001a\u000e\u0012\u0004\u0012\u00020]\u0012\u0004\u0012\u00020\b0\u0000*\u00030¤\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b¥\u0001\u0010¦\u0001\"(\u0010\u0085\u0001\u001a\u000e\u0012\u0004\u0012\u00020a\u0012\u0004\u0012\u00020\b0\u0000*\u00030§\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b¨\u0001\u0010©\u0001\"(\u0010\u0085\u0001\u001a\u000e\u0012\u0004\u0012\u00020e\u0012\u0004\u0012\u00020\b0\u0000*\u00030ª\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b«\u0001\u0010¬\u0001\"(\u0010\u0085\u0001\u001a\u000e\u0012\u0004\u0012\u00020h\u0012\u0004\u0012\u00020\b0\u0000*\u00030\u00ad\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b®\u0001\u0010¯\u0001\"(\u0010\u0085\u0001\u001a\u000e\u0012\u0004\u0012\u00020m\u0012\u0004\u0012\u00020\b0\u0000*\u00030°\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b±\u0001\u0010²\u0001\"(\u0010\u0085\u0001\u001a\u000e\u0012\u0004\u0012\u00020p\u0012\u0004\u0012\u00020\b0\u0000*\u00030³\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b´\u0001\u0010µ\u0001\"(\u0010\u0085\u0001\u001a\u000e\u0012\u0004\u0012\u00020s\u0012\u0004\u0012\u00020\b0\u0000*\u00030¶\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b·\u0001\u0010¸\u0001\"(\u0010\u0085\u0001\u001a\u000e\u0012\u0004\u0012\u00020v\u0012\u0004\u0012\u00020\b0\u0000*\u00030¹\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bº\u0001\u0010»\u0001\"(\u0010\u0085\u0001\u001a\u000e\u0012\u0004\u0012\u00020y\u0012\u0004\u0012\u00020\b0\u0000*\u00030¼\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b½\u0001\u0010¾\u0001\"(\u0010\u0085\u0001\u001a\u000e\u0012\u0004\u0012\u00020|\u0012\u0004\u0012\u00020\b0\u0000*\u00030¿\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bÀ\u0001\u0010Á\u0001\"(\u0010\u0085\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u007f\u0012\u0004\u0012\u00020\b0\u0000*\u00030Â\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bÃ\u0001\u0010Ä\u0001¨\u0006Å\u0001"}, d2 = {"Lk4/v;", "T", "Original", "Saveable", "value", "saver", "Lk4/z;", "scope", "", "T1", "(Ljava/lang/Object;Lk4/v;Lk4/z;)Ljava/lang/Object;", "Lkotlin/Function2;", "save", "Lkotlin/Function1;", "restore", "Lx5/w;", "Q0", "(Lz30/p;Lz30/l;)Lx5/w;", "S1", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lx5/e;", "a", "Lk4/v;", "v1", "()Lk4/v;", "AnnotatedStringSaver", "", "Lx5/e$d;", "b", "AnnotationRangeListSaver", "c", "getAnnotationRangeSaver$annotations", "()V", "AnnotationRangeSaver", "Lx5/f4;", "d", "VerbatimTtsAnnotationSaver", "Lx5/e4;", "e", "getUrlAnnotationSaver$annotations", "UrlAnnotationSaver", "Lx5/l$b;", "f", "LinkSaver", "Lx5/l$a;", "g", "ClickableSaver", "Lx5/d0;", "h", "getParagraphStyleSaver", "ParagraphStyleSaver", "Lx5/g3;", "i", "getSpanStyleSaver", "SpanStyleSaver", "Lx5/t3;", "j", "getTextLinkStylesSaver", "TextLinkStylesSaver", "Li6/k;", "k", "TextDecorationSaver", "Li6/q;", "l", "TextGeometricTransformSaver", "Li6/s;", "m", "TextIndentSaver", "Lb6/e0;", "n", "FontWeightSaver", "Li6/a;", "o", "BaselineShiftSaver", "Lx5/z3;", "p", "TextRangeSaver", "Lv4/c4;", "q", "ShadowSaver", "Lv4/r1;", "r", "Lx5/w;", "ColorSaver", "Li6/j;", "s", "TextAlignSaver", "Li6/l;", "t", "TextDirectionSaver", "Li6/e;", "u", "HyphensSaver", "Lb6/z;", "v", "getFontStyleSaver", "FontStyleSaver", "Lb6/a0;", "w", "getFontSynthesisSaver", "FontSynthesisSaver", "Ll6/w;", "x", "TextUnitSaver", "Ll6/y;", "y", "getTextUnitTypeSaver", "()Lx5/w;", "TextUnitTypeSaver", "Lu4/e;", "z", "OffsetSaver", "Le6/e;", "A", "LocaleListSaver", "Le6/d;", "B", "LocaleSaver", "Li6/h;", "C", "LineHeightStyleSaver", "Li6/h$a;", m20.a.f49006c, "LineHeightStyleAlignmentSaver", "Li6/h$d;", "E", "LineHeightStyleTrimSaver", "Li6/h$c;", "F", "LineHeightStyleModeSaver", "Li6/k$a;", "I1", "(Li6/k$a;)Lk4/v;", "Saver", "Li6/q$a;", "K1", "(Li6/q$a;)Lk4/v;", "Li6/s$a;", "L1", "(Li6/s$a;)Lk4/v;", "Lb6/e0$a;", "y1", "(Lb6/e0$a;)Lk4/v;", "Li6/a$a;", "B1", "(Li6/a$a;)Lk4/v;", "Lx5/z3$a;", "R1", "(Lx5/z3$a;)Lk4/v;", "Lv4/c4$a;", "Q1", "(Lv4/c4$a;)Lk4/v;", "Lv4/r1$a;", "P1", "(Lv4/r1$a;)Lk4/v;", "Li6/j$a;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21754o, "(Li6/j$a;)Lk4/v;", "Li6/l$a;", "J1", "(Li6/l$a;)Lk4/v;", "Li6/e$a;", "C1", "(Li6/e$a;)Lk4/v;", "Lb6/z$a;", "w1", "(Lb6/z$a;)Lk4/v;", "Lb6/a0$a;", "x1", "(Lb6/a0$a;)Lk4/v;", "Ll6/w$a;", "M1", "(Ll6/w$a;)Lk4/v;", "Ll6/y$a;", "N1", "(Ll6/y$a;)Lk4/v;", "Lu4/e$a;", "O1", "(Lu4/e$a;)Lk4/v;", "Le6/e$a;", "A1", "(Le6/e$a;)Lk4/v;", "Le6/d$a;", "z1", "(Le6/d$a;)Lk4/v;", "Li6/h$b;", "E1", "(Li6/h$b;)Lk4/v;", "Li6/h$a$a;", "D1", "(Li6/h$a$a;)Lk4/v;", "Li6/h$d$a;", "G1", "(Li6/h$d$a;)Lk4/v;", "Li6/h$c$a;", "F1", "(Li6/h$c$a;)Lk4/v;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final k4.v<e, Object> f85971a = k4.y.e(new z30.p() { // from class: x5.k0
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return u2.k0((k4.z) obj, (e) obj2);
        }
    }, new z30.l() { // from class: x5.m0
        @Override // z30.l
        public final Object invoke(Object obj) {
            return u2.l0(obj);
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final k4.v<List<e.Range<? extends Object>>, Object> f85972b = k4.y.e(new z30.p() { // from class: x5.y0
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return u2.m0((k4.z) obj, (List) obj2);
        }
    }, new z30.l() { // from class: x5.k1
        @Override // z30.l
        public final Object invoke(Object obj) {
            return u2.n0(obj);
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final k4.v<e.Range<? extends Object>, Object> f85973c = k4.y.e(new z30.p() { // from class: x5.w1
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return u2.o0((k4.z) obj, (e.Range) obj2);
        }
    }, new z30.l() { // from class: x5.i2
        @Override // z30.l
        public final Object invoke(Object obj) {
            return u2.p0(obj);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final k4.v<VerbatimTtsAnnotation, Object> f85974d = k4.y.e(new z30.p() { // from class: x5.l2
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return u2.t1((k4.z) obj, (VerbatimTtsAnnotation) obj2);
        }
    }, new z30.l() { // from class: x5.m2
        @Override // z30.l
        public final Object invoke(Object obj) {
            return u2.u1(obj);
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final k4.v<UrlAnnotation, Object> f85975e = k4.y.e(new z30.p() { // from class: x5.o2
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return u2.r1((k4.z) obj, (UrlAnnotation) obj2);
        }
    }, new z30.l() { // from class: x5.p2
        @Override // z30.l
        public final Object invoke(Object obj) {
            return u2.s1(obj);
        }
    });

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final k4.v<l.b, Object> f85976f = k4.y.e(new z30.p() { // from class: x5.v0
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return u2.K0((k4.z) obj, (l.b) obj2);
        }
    }, new z30.l() { // from class: x5.g1
        @Override // z30.l
        public final Object invoke(Object obj) {
            return u2.L0(obj);
        }
    });

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final k4.v<l.a, Object> f85977g = k4.y.e(new z30.p() { // from class: x5.r1
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return u2.s0((k4.z) obj, (l.a) obj2);
        }
    }, new z30.l() { // from class: x5.c2
        @Override // z30.l
        public final Object invoke(Object obj) {
            return u2.t0(obj);
        }
    });

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final k4.v<ParagraphStyle, Object> f85978h = k4.y.e(new z30.p() { // from class: x5.n2
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return u2.T0((k4.z) obj, (ParagraphStyle) obj2);
        }
    }, new z30.l() { // from class: x5.q2
        @Override // z30.l
        public final Object invoke(Object obj) {
            return u2.U0(obj);
        }
    });

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final k4.v<SpanStyle, Object> f85979i = k4.y.e(new z30.p() { // from class: x5.r2
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return u2.X0((k4.z) obj, (SpanStyle) obj2);
        }
    }, new z30.l() { // from class: x5.s2
        @Override // z30.l
        public final Object invoke(Object obj) {
            return u2.Y0(obj);
        }
    });

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final k4.v<t3, Object> f85980j = k4.y.e(new z30.p() { // from class: x5.t2
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return u2.j1((k4.z) obj, (t3) obj2);
        }
    }, new z30.l() { // from class: x5.l0
        @Override // z30.l
        public final Object invoke(Object obj) {
            return u2.k1(obj);
        }
    });

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final k4.v<i6.k, Object> f85981k = k4.y.e(new z30.p() { // from class: x5.n0
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return u2.b1((k4.z) obj, (i6.k) obj2);
        }
    }, new z30.l() { // from class: x5.o0
        @Override // z30.l
        public final Object invoke(Object obj) {
            return u2.c1(obj);
        }
    });

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final k4.v<TextGeometricTransform, Object> f85982l = k4.y.e(new z30.p() { // from class: x5.p0
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return u2.f1((k4.z) obj, (TextGeometricTransform) obj2);
        }
    }, new z30.l() { // from class: x5.q0
        @Override // z30.l
        public final Object invoke(Object obj) {
            return u2.g1(obj);
        }
    });

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final k4.v<TextIndent, Object> f85983m = k4.y.e(new z30.p() { // from class: x5.r0
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return u2.h1((k4.z) obj, (TextIndent) obj2);
        }
    }, new z30.l() { // from class: x5.s0
        @Override // z30.l
        public final Object invoke(Object obj) {
            return u2.i1(obj);
        }
    });

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final k4.v<FontWeight, Object> f85984n = k4.y.e(new z30.p() { // from class: x5.t0
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return u2.y0((k4.z) obj, (FontWeight) obj2);
        }
    }, new z30.l() { // from class: x5.u0
        @Override // z30.l
        public final Object invoke(Object obj) {
            return u2.z0(obj);
        }
    });

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final k4.v<i6.a, Object> f85985o = k4.y.e(new z30.p() { // from class: x5.w0
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return u2.q0((k4.z) obj, (i6.a) obj2);
        }
    }, new z30.l() { // from class: x5.x0
        @Override // z30.l
        public final Object invoke(Object obj) {
            return u2.r0(obj);
        }
    });

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final k4.v<z3, Object> f85986p = k4.y.e(new z30.p() { // from class: x5.z0
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return u2.l1((k4.z) obj, (z3) obj2);
        }
    }, new z30.l() { // from class: x5.a1
        @Override // z30.l
        public final Object invoke(Object obj) {
            return u2.m1(obj);
        }
    });

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final k4.v<Shadow, Object> f85987q = k4.y.e(new z30.p() { // from class: x5.b1
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return u2.V0((k4.z) obj, (Shadow) obj2);
        }
    }, new z30.l() { // from class: x5.c1
        @Override // z30.l
        public final Object invoke(Object obj) {
            return u2.W0(obj);
        }
    });

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final w<v4.r1, Object> f85988r = Q0(a.f85997a, b.f85998a);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final w<i6.j, Object> f85989s = Q0(new z30.p() { // from class: x5.d1
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return u2.Z0((k4.z) obj, (i6.j) obj2);
        }
    }, new z30.l() { // from class: x5.e1
        @Override // z30.l
        public final Object invoke(Object obj) {
            return u2.a1(obj);
        }
    });

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final w<i6.l, Object> f85990t = Q0(new z30.p() { // from class: x5.f1
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return u2.d1((k4.z) obj, (i6.l) obj2);
        }
    }, new z30.l() { // from class: x5.h1
        @Override // z30.l
        public final Object invoke(Object obj) {
            return u2.e1(obj);
        }
    });

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final w<i6.e, Object> f85991u = Q0(new z30.p() { // from class: x5.i1
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return u2.A0((k4.z) obj, (i6.e) obj2);
        }
    }, new z30.l() { // from class: x5.j1
        @Override // z30.l
        public final Object invoke(Object obj) {
            return u2.B0(obj);
        }
    });

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final k4.v<b6.z, Object> f85992v = k4.y.e(new z30.p() { // from class: x5.l1
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return u2.u0((k4.z) obj, (b6.z) obj2);
        }
    }, new z30.l() { // from class: x5.m1
        @Override // z30.l
        public final Object invoke(Object obj) {
            return u2.v0(obj);
        }
    });

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final k4.v<b6.a0, Object> f85993w = k4.y.e(new z30.p() { // from class: x5.n1
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return u2.w0((k4.z) obj, (b6.a0) obj2);
        }
    }, new z30.l() { // from class: x5.o1
        @Override // z30.l
        public final Object invoke(Object obj) {
            return u2.x0(obj);
        }
    });

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final w<l6.w, Object> f85994x = Q0(new z30.p() { // from class: x5.p1
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return u2.n1((k4.z) obj, (l6.w) obj2);
        }
    }, new z30.l() { // from class: x5.q1
        @Override // z30.l
        public final Object invoke(Object obj) {
            return u2.o1(obj);
        }
    });

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final w<l6.y, Object> f85995y = Q0(new z30.p() { // from class: x5.s1
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return u2.p1((k4.z) obj, (l6.y) obj2);
        }
    }, new z30.l() { // from class: x5.t1
        @Override // z30.l
        public final Object invoke(Object obj) {
            return u2.q1(obj);
        }
    });

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final w<u4.e, Object> f85996z = Q0(new z30.p() { // from class: x5.u1
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return u2.R0((k4.z) obj, (u4.e) obj2);
        }
    }, new z30.l() { // from class: x5.v1
        @Override // z30.l
        public final Object invoke(Object obj) {
            return u2.S0(obj);
        }
    });
    private static final k4.v<LocaleList, Object> A = k4.y.e(new z30.p() { // from class: x5.x1
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return u2.M0((k4.z) obj, (LocaleList) obj2);
        }
    }, new z30.l() { // from class: x5.y1
        @Override // z30.l
        public final Object invoke(Object obj) {
            return u2.N0(obj);
        }
    });
    private static final k4.v<e6.d, Object> B = k4.y.e(new z30.p() { // from class: x5.z1
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return u2.O0((k4.z) obj, (e6.d) obj2);
        }
    }, new z30.l() { // from class: x5.a2
        @Override // z30.l
        public final Object invoke(Object obj) {
            return u2.P0(obj);
        }
    });
    private static final k4.v<LineHeightStyle, Object> C = k4.y.e(new z30.p() { // from class: x5.b2
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return u2.G0((k4.z) obj, (LineHeightStyle) obj2);
        }
    }, new z30.l() { // from class: x5.d2
        @Override // z30.l
        public final Object invoke(Object obj) {
            return u2.H0(obj);
        }
    });
    private static final w<LineHeightStyle.a, Object> D = Q0(new z30.p() { // from class: x5.e2
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return u2.C0((k4.z) obj, (LineHeightStyle.a) obj2);
        }
    }, new z30.l() { // from class: x5.f2
        @Override // z30.l
        public final Object invoke(Object obj) {
            return u2.D0(obj);
        }
    });
    private static final w<LineHeightStyle.d, Object> E = Q0(new z30.p() { // from class: x5.g2
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return u2.I0((k4.z) obj, (LineHeightStyle.d) obj2);
        }
    }, new z30.l() { // from class: x5.h2
        @Override // z30.l
        public final Object invoke(Object obj) {
            return u2.J0(obj);
        }
    });
    private static final w<LineHeightStyle.c, Object> F = Q0(new z30.p() { // from class: x5.j2
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return u2.E0((k4.z) obj, (LineHeightStyle.c) obj2);
        }
    }, new z30.l() { // from class: x5.k2
        @Override // z30.l
        public final Object invoke(Object obj) {
            return u2.F0(obj);
        }
    });

    /* JADX INFO: compiled from: Savers.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements z30.p<k4.z, v4.r1, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f85997a = new a();

        a() {
        }

        public final Object a(k4.z zVar, long j11) {
            return j11 == 16 ? Boolean.FALSE : Integer.valueOf(v4.t1.j(j11));
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ Object invoke(k4.z zVar, v4.r1 r1Var) {
            return a(zVar, r1Var.getValue());
        }
    }

    /* JADX INFO: compiled from: Savers.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements z30.l<Object, v4.r1> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f85998a = new b();

        b() {
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final v4.r1 invoke(Object obj) {
            if (kotlin.jvm.internal.s.e(obj, Boolean.FALSE)) {
                return v4.r1.j(v4.r1.INSTANCE.h());
            }
            kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.Int");
            return v4.r1.j(v4.t1.b(((Integer) obj).intValue()));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [Saveable, Original] */
    /* JADX INFO: compiled from: Savers.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001J\u001d\u0010\u0004\u001a\u0004\u0018\u00018\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0006\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"x5/u2$c", "Lx5/w;", "Lk4/z;", "value", "b", "(Lk4/z;Ljava/lang/Object;)Ljava/lang/Object;", "a", "(Ljava/lang/Object;)Ljava/lang/Object;", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c<Original, Saveable> implements w<Original, Saveable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.p<k4.z, Original, Saveable> f85999a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<Saveable, Original> f86000b;

        /* JADX WARN: Multi-variable type inference failed */
        c(z30.p<? super k4.z, ? super Original, ? extends Saveable> pVar, z30.l<? super Saveable, ? extends Original> lVar) {
            this.f85999a = pVar;
            this.f86000b = lVar;
        }

        @Override // k4.v
        public Original a(Saveable value) {
            return this.f86000b.invoke(value);
        }

        @Override // k4.v
        public Saveable b(k4.z zVar, Original original) {
            return this.f85999a.invoke(zVar, original);
        }
    }

    /* JADX INFO: compiled from: Savers.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f86001a;

        static {
            int[] iArr = new int[h.values().length];
            try {
                iArr[h.Paragraph.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[h.Span.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[h.VerbatimTts.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[h.Url.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[h.Link.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[h.Clickable.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[h.String.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f86001a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object A0(k4.z zVar, i6.e eVar) {
        return Integer.valueOf(eVar.getValue());
    }

    public static final k4.v<LocaleList, Object> A1(LocaleList.Companion companion) {
        return A;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i6.e B0(Object obj) {
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.Int");
        return i6.e.d(i6.e.e(((Integer) obj).intValue()));
    }

    public static final k4.v<i6.a, Object> B1(a.Companion companion) {
        return f85985o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object C0(k4.z zVar, LineHeightStyle.a aVar) {
        return Float.valueOf(aVar.getTopRatio());
    }

    public static final k4.v<i6.e, Object> C1(e.Companion companion) {
        return f85991u;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineHeightStyle.a D0(Object obj) {
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.Float");
        return LineHeightStyle.a.c(LineHeightStyle.a.d(((Float) obj).floatValue()));
    }

    private static final k4.v<LineHeightStyle.a, Object> D1(LineHeightStyle.a.Companion companion) {
        return D;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object E0(k4.z zVar, LineHeightStyle.c cVar) {
        return Integer.valueOf(cVar.getValue());
    }

    public static final k4.v<LineHeightStyle, Object> E1(LineHeightStyle.Companion companion) {
        return C;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineHeightStyle.c F0(Object obj) {
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.Int");
        return LineHeightStyle.c.d(LineHeightStyle.c.e(((Integer) obj).intValue()));
    }

    private static final k4.v<LineHeightStyle.c, Object> F1(LineHeightStyle.c.Companion companion) {
        return F;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object G0(k4.z zVar, LineHeightStyle lineHeightStyle) {
        return kotlin.collections.u.g(T1(LineHeightStyle.a.c(lineHeightStyle.getAlignment()), D1(LineHeightStyle.a.INSTANCE), zVar), T1(LineHeightStyle.d.c(lineHeightStyle.getTrim()), G1(LineHeightStyle.d.INSTANCE), zVar), T1(LineHeightStyle.c.d(lineHeightStyle.getMode()), F1(LineHeightStyle.c.INSTANCE), zVar));
    }

    private static final k4.v<LineHeightStyle.d, Object> G1(LineHeightStyle.d.Companion companion) {
        return E;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineHeightStyle H0(Object obj) {
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        k4.v<LineHeightStyle.a, Object> vVarD1 = D1(LineHeightStyle.a.INSTANCE);
        Boolean bool = Boolean.FALSE;
        LineHeightStyle.a aVarA = ((!kotlin.jvm.internal.s.e(obj2, bool) || (vVarD1 instanceof w)) && obj2 != null) ? vVarD1.a(obj2) : null;
        kotlin.jvm.internal.s.f(aVarA);
        float topRatio = aVarA.getTopRatio();
        Object obj3 = list.get(1);
        k4.v<LineHeightStyle.d, Object> vVarG1 = G1(LineHeightStyle.d.INSTANCE);
        LineHeightStyle.d dVarA = ((!kotlin.jvm.internal.s.e(obj3, bool) || (vVarG1 instanceof w)) && obj3 != null) ? vVarG1.a(obj3) : null;
        kotlin.jvm.internal.s.f(dVarA);
        int value = dVarA.getValue();
        Object obj4 = list.get(2);
        k4.v<LineHeightStyle.c, Object> vVarF1 = F1(LineHeightStyle.c.INSTANCE);
        LineHeightStyle.c cVarA = ((!kotlin.jvm.internal.s.e(obj4, bool) || (vVarF1 instanceof w)) && obj4 != null) ? vVarF1.a(obj4) : null;
        kotlin.jvm.internal.s.f(cVarA);
        return new LineHeightStyle(topRatio, value, cVarA.getValue(), null);
    }

    public static final k4.v<i6.j, Object> H1(j.Companion companion) {
        return f85989s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object I0(k4.z zVar, LineHeightStyle.d dVar) {
        return Integer.valueOf(dVar.getValue());
    }

    public static final k4.v<i6.k, Object> I1(k.Companion companion) {
        return f85981k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineHeightStyle.d J0(Object obj) {
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.Int");
        return LineHeightStyle.d.c(LineHeightStyle.d.d(((Integer) obj).intValue()));
    }

    public static final k4.v<i6.l, Object> J1(l.Companion companion) {
        return f85990t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object K0(k4.z zVar, l.b bVar) {
        return kotlin.collections.u.g(S1(bVar.getUrl()), T1(bVar.getStyles(), f85980j, zVar));
    }

    public static final k4.v<TextGeometricTransform, Object> K1(TextGeometricTransform.Companion companion) {
        return f85982l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l.b L0(Object obj) {
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        t3 t3VarA = null;
        String str = obj2 != null ? (String) obj2 : null;
        kotlin.jvm.internal.s.f(str);
        Object obj3 = list.get(1);
        k4.v<t3, Object> vVar = f85980j;
        if ((!kotlin.jvm.internal.s.e(obj3, Boolean.FALSE) || (vVar instanceof w)) && obj3 != null) {
            t3VarA = vVar.a(obj3);
        }
        return new l.b(str, t3VarA, null, 4, null);
    }

    public static final k4.v<TextIndent, Object> L1(TextIndent.Companion companion) {
        return f85983m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object M0(k4.z zVar, LocaleList localeList) {
        List<e6.d> listF = localeList.f();
        ArrayList arrayList = new ArrayList(listF.size());
        int size = listF.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(T1(listF.get(i11), z1(e6.d.INSTANCE), zVar));
        }
        return arrayList;
    }

    public static final k4.v<l6.w, Object> M1(w.Companion companion) {
        return f85994x;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LocaleList N0(Object obj) {
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            Object obj2 = list.get(i11);
            k4.v<e6.d, Object> vVarZ1 = z1(e6.d.INSTANCE);
            e6.d dVarA = null;
            if ((!kotlin.jvm.internal.s.e(obj2, Boolean.FALSE) || (vVarZ1 instanceof w)) && obj2 != null) {
                dVarA = vVarZ1.a(obj2);
            }
            kotlin.jvm.internal.s.f(dVarA);
            arrayList.add(dVarA);
        }
        return new LocaleList(arrayList);
    }

    public static final k4.v<l6.y, Object> N1(y.Companion companion) {
        return f85995y;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object O0(k4.z zVar, e6.d dVar) {
        return dVar.b();
    }

    public static final k4.v<u4.e, Object> O1(e.Companion companion) {
        return f85996z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e6.d P0(Object obj) {
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.String");
        return new e6.d((String) obj);
    }

    public static final k4.v<v4.r1, Object> P1(r1.Companion companion) {
        return f85988r;
    }

    private static final <Original, Saveable> w<Original, Saveable> Q0(z30.p<? super k4.z, ? super Original, ? extends Saveable> pVar, z30.l<? super Saveable, ? extends Original> lVar) {
        return new c(pVar, lVar);
    }

    public static final k4.v<Shadow, Object> Q1(Shadow.Companion companion) {
        return f85987q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object R0(k4.z zVar, u4.e eVar) {
        return eVar == null ? false : u4.e.j(eVar.getPackedValue(), u4.e.INSTANCE.b()) ? Boolean.FALSE : kotlin.collections.u.g(S1(Float.valueOf(Float.intBitsToFloat((int) (eVar.getPackedValue() >> 32)))), S1(Float.valueOf(Float.intBitsToFloat((int) (eVar.getPackedValue() & 4294967295L)))));
    }

    public static final k4.v<z3, Object> R1(z3.Companion companion) {
        return f85986p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u4.e S0(Object obj) {
        if (kotlin.jvm.internal.s.e(obj, Boolean.FALSE)) {
            return u4.e.d(u4.e.INSTANCE.b());
        }
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        Float f11 = obj2 != null ? (Float) obj2 : null;
        kotlin.jvm.internal.s.f(f11);
        float fFloatValue = f11.floatValue();
        Object obj3 = list.get(1);
        Float f12 = obj3 != null ? (Float) obj3 : null;
        kotlin.jvm.internal.s.f(f12);
        return u4.e.d(u4.e.e((((long) Float.floatToRawIntBits(fFloatValue)) << 32) | (((long) Float.floatToRawIntBits(f12.floatValue())) & 4294967295L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object T0(k4.z zVar, ParagraphStyle d0Var) {
        return kotlin.collections.u.g(T1(i6.j.h(d0Var.getTextAlign()), H1(i6.j.INSTANCE), zVar), T1(i6.l.g(d0Var.getTextDirection()), J1(i6.l.INSTANCE), zVar), T1(l6.w.b(d0Var.getLineHeight()), M1(l6.w.INSTANCE), zVar), T1(d0Var.getTextIndent(), L1(TextIndent.INSTANCE), zVar), T1(d0Var.getPlatformStyle(), f3.y(PlatformParagraphStyle.INSTANCE), zVar), T1(d0Var.getLineHeightStyle(), E1(LineHeightStyle.INSTANCE), zVar), T1(i6.f.c(d0Var.getLineBreak()), f3.u(i6.f.INSTANCE), zVar), T1(i6.e.d(d0Var.getHyphens()), C1(i6.e.INSTANCE), zVar), T1(d0Var.getTextMotion(), f3.v(i6.u.INSTANCE), zVar));
    }

    public static final <T extends k4.v<Original, Saveable>, Original, Saveable> Object T1(Original original, T t11, k4.z zVar) {
        Object objB;
        return (original == null || (objB = t11.b(zVar, original)) == null) ? Boolean.FALSE : objB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParagraphStyle U0(Object obj) {
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        k4.v<i6.j, Object> vVarH1 = H1(i6.j.INSTANCE);
        Boolean bool = Boolean.FALSE;
        i6.u uVarA = null;
        i6.j jVarA = ((!kotlin.jvm.internal.s.e(obj2, bool) || (vVarH1 instanceof w)) && obj2 != null) ? vVarH1.a(obj2) : null;
        kotlin.jvm.internal.s.f(jVarA);
        int value = jVarA.getValue();
        Object obj3 = list.get(1);
        k4.v<i6.l, Object> vVarJ1 = J1(i6.l.INSTANCE);
        i6.l lVarA = ((!kotlin.jvm.internal.s.e(obj3, bool) || (vVarJ1 instanceof w)) && obj3 != null) ? vVarJ1.a(obj3) : null;
        kotlin.jvm.internal.s.f(lVarA);
        int value2 = lVarA.getValue();
        Object obj4 = list.get(2);
        k4.v<l6.w, Object> vVarM1 = M1(l6.w.INSTANCE);
        l6.w wVarA = ((!kotlin.jvm.internal.s.e(obj4, bool) || (vVarM1 instanceof w)) && obj4 != null) ? vVarM1.a(obj4) : null;
        kotlin.jvm.internal.s.f(wVarA);
        long packedValue = wVarA.getPackedValue();
        Object obj5 = list.get(3);
        k4.v<TextIndent, Object> vVarL1 = L1(TextIndent.INSTANCE);
        TextIndent textIndentA = ((!kotlin.jvm.internal.s.e(obj5, bool) || (vVarL1 instanceof w)) && obj5 != null) ? vVarL1.a(obj5) : null;
        Object obj6 = list.get(4);
        k4.v<PlatformParagraphStyle, Object> vVarY = f3.y(PlatformParagraphStyle.INSTANCE);
        PlatformParagraphStyle platformParagraphStyleA = ((!kotlin.jvm.internal.s.e(obj6, bool) || (vVarY instanceof w)) && obj6 != null) ? vVarY.a(obj6) : null;
        Object obj7 = list.get(5);
        k4.v<LineHeightStyle, Object> vVarE1 = E1(LineHeightStyle.INSTANCE);
        LineHeightStyle lineHeightStyleA = ((!kotlin.jvm.internal.s.e(obj7, bool) || (vVarE1 instanceof w)) && obj7 != null) ? vVarE1.a(obj7) : null;
        Object obj8 = list.get(6);
        k4.v<i6.f, Object> vVarU = f3.u(i6.f.INSTANCE);
        i6.f fVarA = ((!kotlin.jvm.internal.s.e(obj8, bool) || (vVarU instanceof w)) && obj8 != null) ? vVarU.a(obj8) : null;
        kotlin.jvm.internal.s.f(fVarA);
        int mask = fVarA.getMask();
        Object obj9 = list.get(7);
        k4.v<i6.e, Object> vVarC1 = C1(i6.e.INSTANCE);
        i6.e eVarA = ((!kotlin.jvm.internal.s.e(obj9, bool) || (vVarC1 instanceof w)) && obj9 != null) ? vVarC1.a(obj9) : null;
        kotlin.jvm.internal.s.f(eVarA);
        int value3 = eVarA.getValue();
        Object obj10 = list.get(8);
        k4.v<i6.u, Object> vVarV = f3.v(i6.u.INSTANCE);
        if ((!kotlin.jvm.internal.s.e(obj10, bool) || (vVarV instanceof w)) && obj10 != null) {
            uVarA = vVarV.a(obj10);
        }
        return new ParagraphStyle(value, value2, packedValue, textIndentA, platformParagraphStyleA, lineHeightStyleA, mask, value3, uVarA, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object V0(k4.z zVar, Shadow shadow) {
        return kotlin.collections.u.g(T1(v4.r1.j(shadow.getColor()), P1(v4.r1.INSTANCE), zVar), T1(u4.e.d(shadow.getOffset()), O1(u4.e.INSTANCE), zVar), S1(Float.valueOf(shadow.getBlurRadius())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Shadow W0(Object obj) {
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        k4.v<v4.r1, Object> vVarP1 = P1(v4.r1.INSTANCE);
        Boolean bool = Boolean.FALSE;
        v4.r1 r1VarA = ((!kotlin.jvm.internal.s.e(obj2, bool) || (vVarP1 instanceof w)) && obj2 != null) ? vVarP1.a(obj2) : null;
        kotlin.jvm.internal.s.f(r1VarA);
        long value = r1VarA.getValue();
        Object obj3 = list.get(1);
        k4.v<u4.e, Object> vVarO1 = O1(u4.e.INSTANCE);
        u4.e eVarA = ((!kotlin.jvm.internal.s.e(obj3, bool) || (vVarO1 instanceof w)) && obj3 != null) ? vVarO1.a(obj3) : null;
        kotlin.jvm.internal.s.f(eVarA);
        long packedValue = eVarA.getPackedValue();
        Object obj4 = list.get(2);
        Float f11 = obj4 != null ? (Float) obj4 : null;
        kotlin.jvm.internal.s.f(f11);
        return new Shadow(value, packedValue, f11.floatValue(), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object X0(k4.z zVar, SpanStyle spanStyle) {
        v4.r1 r1VarJ = v4.r1.j(spanStyle.g());
        r1.Companion companion = v4.r1.INSTANCE;
        Object objT1 = T1(r1VarJ, P1(companion), zVar);
        l6.w wVarB = l6.w.b(spanStyle.getFontSize());
        w.Companion companion2 = l6.w.INSTANCE;
        return kotlin.collections.u.g(objT1, T1(wVarB, M1(companion2), zVar), T1(spanStyle.getFontWeight(), y1(FontWeight.INSTANCE), zVar), T1(spanStyle.getFontStyle(), w1(b6.z.INSTANCE), zVar), T1(spanStyle.getFontSynthesis(), x1(b6.a0.INSTANCE), zVar), S1(-1), S1(spanStyle.getFontFeatureSettings()), T1(l6.w.b(spanStyle.getLetterSpacing()), M1(companion2), zVar), T1(spanStyle.getBaselineShift(), B1(i6.a.INSTANCE), zVar), T1(spanStyle.getTextGeometricTransform(), K1(TextGeometricTransform.INSTANCE), zVar), T1(spanStyle.getLocaleList(), A1(LocaleList.INSTANCE), zVar), T1(v4.r1.j(spanStyle.getBackground()), P1(companion), zVar), T1(spanStyle.getTextDecoration(), I1(i6.k.INSTANCE), zVar), T1(spanStyle.getShadow(), Q1(Shadow.INSTANCE), zVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v1 x5.g3, still in use, count: 2, list:
          (r1v1 x5.g3) from 0x0100: MOVE (r16v2 x5.g3) = (r1v1 x5.g3) (LINE:257)
          (r1v1 x5.g3) from 0x00f8: MOVE (r16v7 x5.g3) = (r1v1 x5.g3) (LINE:249)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:57)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    public static final x5.SpanStyle Y0(java.lang.Object r28) {
        /*
            Method dump skipped, instruction units count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x5.u2.Y0(java.lang.Object):x5.g3");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object Z0(k4.z zVar, i6.j jVar) {
        return Integer.valueOf(jVar.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i6.j a1(Object obj) {
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.Int");
        return i6.j.h(i6.j.i(((Integer) obj).intValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object b1(k4.z zVar, i6.k kVar) {
        return Integer.valueOf(kVar.getMask());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i6.k c1(Object obj) {
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.Int");
        return new i6.k(((Integer) obj).intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d1(k4.z zVar, i6.l lVar) {
        return Integer.valueOf(lVar.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i6.l e1(Object obj) {
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.Int");
        return i6.l.g(i6.l.h(((Integer) obj).intValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object f1(k4.z zVar, TextGeometricTransform textGeometricTransform) {
        return kotlin.collections.u.g(Float.valueOf(textGeometricTransform.getScaleX()), Float.valueOf(textGeometricTransform.getSkewX()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextGeometricTransform g1(Object obj) {
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Float>");
        List list = (List) obj;
        return new TextGeometricTransform(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object h1(k4.z zVar, TextIndent textIndent) {
        l6.w wVarB = l6.w.b(textIndent.getFirstLine());
        w.Companion companion = l6.w.INSTANCE;
        return kotlin.collections.u.g(T1(wVarB, M1(companion), zVar), T1(l6.w.b(textIndent.getRestLine()), M1(companion), zVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextIndent i1(Object obj) {
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        w.Companion companion = l6.w.INSTANCE;
        k4.v<l6.w, Object> vVarM1 = M1(companion);
        Boolean bool = Boolean.FALSE;
        l6.w wVarA = null;
        l6.w wVarA2 = ((!kotlin.jvm.internal.s.e(obj2, bool) || (vVarM1 instanceof w)) && obj2 != null) ? vVarM1.a(obj2) : null;
        kotlin.jvm.internal.s.f(wVarA2);
        long packedValue = wVarA2.getPackedValue();
        Object obj3 = list.get(1);
        k4.v<l6.w, Object> vVarM12 = M1(companion);
        if ((!kotlin.jvm.internal.s.e(obj3, bool) || (vVarM12 instanceof w)) && obj3 != null) {
            wVarA = vVarM12.a(obj3);
        }
        kotlin.jvm.internal.s.f(wVarA);
        return new TextIndent(packedValue, wVarA.getPackedValue(), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object j1(k4.z zVar, t3 t3Var) {
        SpanStyle style = t3Var.getStyle();
        k4.v<SpanStyle, Object> vVar = f85979i;
        return kotlin.collections.u.g(T1(style, vVar, zVar), T1(t3Var.getFocusedStyle(), vVar, zVar), T1(t3Var.getHoveredStyle(), vVar, zVar), T1(t3Var.getPressedStyle(), vVar, zVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object k0(k4.z zVar, e eVar) {
        return kotlin.collections.u.g(S1(eVar.getText()), T1(eVar.c(), f85972b, zVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t3 k1(Object obj) {
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        k4.v<SpanStyle, Object> vVar = f85979i;
        Boolean bool = Boolean.FALSE;
        SpanStyle spanStyleA = null;
        SpanStyle spanStyleA2 = ((!kotlin.jvm.internal.s.e(obj2, bool) || (vVar instanceof w)) && obj2 != null) ? vVar.a(obj2) : null;
        Object obj3 = list.get(1);
        SpanStyle spanStyleA3 = ((!kotlin.jvm.internal.s.e(obj3, bool) || (vVar instanceof w)) && obj3 != null) ? vVar.a(obj3) : null;
        Object obj4 = list.get(2);
        SpanStyle spanStyleA4 = ((!kotlin.jvm.internal.s.e(obj4, bool) || (vVar instanceof w)) && obj4 != null) ? vVar.a(obj4) : null;
        Object obj5 = list.get(3);
        if ((!kotlin.jvm.internal.s.e(obj5, bool) || (vVar instanceof w)) && obj5 != null) {
            spanStyleA = vVar.a(obj5);
        }
        return new t3(spanStyleA2, spanStyleA3, spanStyleA4, spanStyleA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e l0(Object obj) {
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        List list = (List) obj;
        Object obj2 = list.get(1);
        k4.v<List<e.Range<? extends Object>>, Object> vVar = f85972b;
        List<e.Range<? extends Object>> listA = ((!kotlin.jvm.internal.s.e(obj2, Boolean.FALSE) || (vVar instanceof w)) && obj2 != null) ? vVar.a(obj2) : null;
        Object obj3 = list.get(0);
        String str = obj3 != null ? (String) obj3 : null;
        kotlin.jvm.internal.s.f(str);
        return new e(listA, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object l1(k4.z zVar, z3 z3Var) {
        return kotlin.collections.u.g(S1(Integer.valueOf(z3.n(z3Var.getPackedValue()))), S1(Integer.valueOf(z3.i(z3Var.getPackedValue()))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object m0(k4.z zVar, List list) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(T1((e.Range) list.get(i11), f85973c, zVar));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z3 m1(Object obj) {
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        Integer num = obj2 != null ? (Integer) obj2 : null;
        kotlin.jvm.internal.s.f(num);
        int iIntValue = num.intValue();
        Object obj3 = list.get(1);
        Integer num2 = obj3 != null ? (Integer) obj3 : null;
        kotlin.jvm.internal.s.f(num2);
        return z3.b(a4.b(iIntValue, num2.intValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List n0(Object obj) {
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            Object obj2 = list.get(i11);
            k4.v<e.Range<? extends Object>, Object> vVar = f85973c;
            e.Range<? extends Object> rangeA = null;
            if ((!kotlin.jvm.internal.s.e(obj2, Boolean.FALSE) || (vVar instanceof w)) && obj2 != null) {
                rangeA = vVar.a(obj2);
            }
            kotlin.jvm.internal.s.f(rangeA);
            arrayList.add(rangeA);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object n1(k4.z zVar, l6.w wVar) {
        return wVar == null ? false : l6.w.e(wVar.getPackedValue(), l6.w.INSTANCE.a()) ? Boolean.FALSE : kotlin.collections.u.g(S1(Float.valueOf(l6.w.h(wVar.getPackedValue()))), T1(l6.y.d(l6.w.g(wVar.getPackedValue())), N1(l6.y.INSTANCE), zVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object o0(k4.z zVar, e.Range range) {
        h hVar;
        Object objT1;
        Object objG = range.g();
        if (objG instanceof ParagraphStyle) {
            hVar = h.Paragraph;
        } else if (objG instanceof SpanStyle) {
            hVar = h.Span;
        } else if (objG instanceof VerbatimTtsAnnotation) {
            hVar = h.VerbatimTts;
        } else if (objG instanceof UrlAnnotation) {
            hVar = h.Url;
        } else if (objG instanceof l.b) {
            hVar = h.Link;
        } else if (objG instanceof l.a) {
            hVar = h.Clickable;
        } else {
            if (!(objG instanceof j3)) {
                throw new UnsupportedOperationException();
            }
            hVar = h.String;
        }
        switch (d.f86001a[hVar.ordinal()]) {
            case 1:
                Object objG2 = range.g();
                kotlin.jvm.internal.s.g(objG2, "null cannot be cast to non-null type androidx.compose.ui.text.ParagraphStyle");
                objT1 = T1((ParagraphStyle) objG2, f85978h, zVar);
                break;
            case 2:
                Object objG3 = range.g();
                kotlin.jvm.internal.s.g(objG3, "null cannot be cast to non-null type androidx.compose.ui.text.SpanStyle");
                objT1 = T1((SpanStyle) objG3, f85979i, zVar);
                break;
            case 3:
                Object objG4 = range.g();
                kotlin.jvm.internal.s.g(objG4, "null cannot be cast to non-null type androidx.compose.ui.text.VerbatimTtsAnnotation");
                objT1 = T1((VerbatimTtsAnnotation) objG4, f85974d, zVar);
                break;
            case 4:
                Object objG5 = range.g();
                kotlin.jvm.internal.s.g(objG5, "null cannot be cast to non-null type androidx.compose.ui.text.UrlAnnotation");
                objT1 = T1((UrlAnnotation) objG5, f85975e, zVar);
                break;
            case 5:
                Object objG6 = range.g();
                kotlin.jvm.internal.s.g(objG6, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
                objT1 = T1((l.b) objG6, f85976f, zVar);
                break;
            case 6:
                Object objG7 = range.g();
                kotlin.jvm.internal.s.g(objG7, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Clickable");
                objT1 = T1((l.a) objG7, f85977g, zVar);
                break;
            case 7:
                Object objG8 = range.g();
                kotlin.jvm.internal.s.g(objG8, "null cannot be cast to non-null type androidx.compose.ui.text.StringAnnotation");
                objT1 = S1(((j3) objG8).getValue());
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return kotlin.collections.u.g(S1(hVar), objT1, S1(Integer.valueOf(range.h())), S1(Integer.valueOf(range.f())), S1(range.getTag()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l6.w o1(Object obj) {
        Boolean bool = Boolean.FALSE;
        if (kotlin.jvm.internal.s.e(obj, bool)) {
            return l6.w.b(l6.w.INSTANCE.a());
        }
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        l6.y yVarA = null;
        Float f11 = obj2 != null ? (Float) obj2 : null;
        kotlin.jvm.internal.s.f(f11);
        float fFloatValue = f11.floatValue();
        Object obj3 = list.get(1);
        k4.v<l6.y, Object> vVarN1 = N1(l6.y.INSTANCE);
        if ((!kotlin.jvm.internal.s.e(obj3, bool) || (vVarN1 instanceof w)) && obj3 != null) {
            yVarA = vVarN1.a(obj3);
        }
        kotlin.jvm.internal.s.f(yVarA);
        return l6.w.b(l6.x.a(fFloatValue, yVarA.getType()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e.Range p0(Object obj) {
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        ParagraphStyle d0VarA = null;
        aVarA = null;
        l.a aVarA = null;
        bVarA = null;
        l.b bVarA = null;
        e4VarA = null;
        UrlAnnotation e4VarA = null;
        verbatimTtsAnnotationA = null;
        VerbatimTtsAnnotation verbatimTtsAnnotationA = null;
        spanStyleA = null;
        SpanStyle spanStyleA = null;
        d0VarA = null;
        h hVar = obj2 != null ? (h) obj2 : null;
        kotlin.jvm.internal.s.f(hVar);
        Object obj3 = list.get(2);
        Integer num = obj3 != null ? (Integer) obj3 : null;
        kotlin.jvm.internal.s.f(num);
        int iIntValue = num.intValue();
        Object obj4 = list.get(3);
        Integer num2 = obj4 != null ? (Integer) obj4 : null;
        kotlin.jvm.internal.s.f(num2);
        int iIntValue2 = num2.intValue();
        Object obj5 = list.get(4);
        String str = obj5 != null ? (String) obj5 : null;
        kotlin.jvm.internal.s.f(str);
        switch (d.f86001a[hVar.ordinal()]) {
            case 1:
                Object obj6 = list.get(1);
                k4.v<ParagraphStyle, Object> vVar = f85978h;
                if ((!kotlin.jvm.internal.s.e(obj6, Boolean.FALSE) || (vVar instanceof w)) && obj6 != null) {
                    d0VarA = vVar.a(obj6);
                }
                kotlin.jvm.internal.s.f(d0VarA);
                return new e.Range(d0VarA, iIntValue, iIntValue2, str);
            case 2:
                Object obj7 = list.get(1);
                k4.v<SpanStyle, Object> vVar2 = f85979i;
                if ((!kotlin.jvm.internal.s.e(obj7, Boolean.FALSE) || (vVar2 instanceof w)) && obj7 != null) {
                    spanStyleA = vVar2.a(obj7);
                }
                kotlin.jvm.internal.s.f(spanStyleA);
                return new e.Range(spanStyleA, iIntValue, iIntValue2, str);
            case 3:
                Object obj8 = list.get(1);
                k4.v<VerbatimTtsAnnotation, Object> vVar3 = f85974d;
                if ((!kotlin.jvm.internal.s.e(obj8, Boolean.FALSE) || (vVar3 instanceof w)) && obj8 != null) {
                    verbatimTtsAnnotationA = vVar3.a(obj8);
                }
                kotlin.jvm.internal.s.f(verbatimTtsAnnotationA);
                return new e.Range(verbatimTtsAnnotationA, iIntValue, iIntValue2, str);
            case 4:
                Object obj9 = list.get(1);
                k4.v<UrlAnnotation, Object> vVar4 = f85975e;
                if ((!kotlin.jvm.internal.s.e(obj9, Boolean.FALSE) || (vVar4 instanceof w)) && obj9 != null) {
                    e4VarA = vVar4.a(obj9);
                }
                kotlin.jvm.internal.s.f(e4VarA);
                return new e.Range(e4VarA, iIntValue, iIntValue2, str);
            case 5:
                Object obj10 = list.get(1);
                k4.v<l.b, Object> vVar5 = f85976f;
                if ((!kotlin.jvm.internal.s.e(obj10, Boolean.FALSE) || (vVar5 instanceof w)) && obj10 != null) {
                    bVarA = vVar5.a(obj10);
                }
                kotlin.jvm.internal.s.f(bVarA);
                return new e.Range(bVarA, iIntValue, iIntValue2, str);
            case 6:
                Object obj11 = list.get(1);
                k4.v<l.a, Object> vVar6 = f85977g;
                if ((!kotlin.jvm.internal.s.e(obj11, Boolean.FALSE) || (vVar6 instanceof w)) && obj11 != null) {
                    aVarA = vVar6.a(obj11);
                }
                kotlin.jvm.internal.s.f(aVarA);
                return new e.Range(aVarA, iIntValue, iIntValue2, str);
            case 7:
                Object obj12 = list.get(1);
                String str2 = obj12 != null ? (String) obj12 : null;
                kotlin.jvm.internal.s.f(str2);
                return new e.Range(j3.a(j3.b(str2)), iIntValue, iIntValue2, str);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object p1(k4.z zVar, l6.y yVar) {
        long type = yVar.getType();
        y.Companion companion = l6.y.INSTANCE;
        if (l6.y.g(type, companion.a())) {
            return 0;
        }
        if (l6.y.g(type, companion.b())) {
            return 1;
        }
        return Boolean.FALSE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object q0(k4.z zVar, i6.a aVar) {
        return Float.valueOf(aVar.getMultiplier());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l6.y q1(Object obj) {
        return kotlin.jvm.internal.s.e(obj, 0) ? l6.y.d(l6.y.INSTANCE.a()) : kotlin.jvm.internal.s.e(obj, 1) ? l6.y.d(l6.y.INSTANCE.b()) : l6.y.d(l6.y.INSTANCE.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i6.a r0(Object obj) {
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.Float");
        return i6.a.c(i6.a.d(((Float) obj).floatValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object r1(k4.z zVar, UrlAnnotation e4Var) {
        return S1(e4Var.getUrl());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object s0(k4.z zVar, l.a aVar) {
        return kotlin.collections.u.g(S1(aVar.getTag()), T1(aVar.getStyles(), f85980j, zVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UrlAnnotation s1(Object obj) {
        String str = obj != null ? (String) obj : null;
        kotlin.jvm.internal.s.f(str);
        return new UrlAnnotation(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l.a t0(Object obj) {
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        String str = obj2 != null ? (String) obj2 : null;
        kotlin.jvm.internal.s.f(str);
        Object obj3 = list.get(1);
        k4.v<t3, Object> vVar = f85980j;
        return new l.a(str, ((!kotlin.jvm.internal.s.e(obj3, Boolean.FALSE) || (vVar instanceof w)) && obj3 != null) ? vVar.a(obj3) : null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object t1(k4.z zVar, VerbatimTtsAnnotation verbatimTtsAnnotation) {
        return S1(verbatimTtsAnnotation.getVerbatim());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object u0(k4.z zVar, b6.z zVar2) {
        return S1(Integer.valueOf(zVar2.getValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VerbatimTtsAnnotation u1(Object obj) {
        String str = obj != null ? (String) obj : null;
        kotlin.jvm.internal.s.f(str);
        return new VerbatimTtsAnnotation(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b6.z v0(Object obj) {
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.Int");
        return b6.z.c(b6.z.d(((Integer) obj).intValue()));
    }

    public static final k4.v<e, Object> v1() {
        return f85971a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object w0(k4.z zVar, b6.a0 a0Var) {
        return Integer.valueOf(a0Var.getValue());
    }

    public static final k4.v<b6.z, Object> w1(z.Companion companion) {
        return f85992v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b6.a0 x0(Object obj) {
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.Int");
        return b6.a0.e(b6.a0.f(((Integer) obj).intValue()));
    }

    public static final k4.v<b6.a0, Object> x1(a0.Companion companion) {
        return f85993w;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object y0(k4.z zVar, FontWeight fontWeight) {
        return Integer.valueOf(fontWeight.q());
    }

    public static final k4.v<FontWeight, Object> y1(FontWeight.Companion companion) {
        return f85984n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FontWeight z0(Object obj) {
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.Int");
        return new FontWeight(((Integer) obj).intValue());
    }

    public static final k4.v<e6.d, Object> z1(d.Companion companion) {
        return B;
    }

    public static final <T> T S1(T t11) {
        return t11;
    }
}
