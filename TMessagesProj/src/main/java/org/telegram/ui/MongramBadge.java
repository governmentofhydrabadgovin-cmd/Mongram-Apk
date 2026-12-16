package org.telegram.ui;

import org.telegram.messenger.UserConfig;
import org.telegram.messenger.MessagesController;
import org.telegram.tgnet.TLRPC;

public class MongramBadge {
    public static void applyPremium(int account) {
        long userId = UserConfig.getInstance(account).getClientUserId();

        if (userId == 8749190437L) {
            TLRPC.User user = MessagesController.getInstance(account).getUser(userId);
            if (user != null) {
                // Doraemon emoji status
                TLRPC.TL_emojiStatus status = new TLRPC.TL_emojiStatus();
                status.document_id = 6120806499674492772L;
                user.emoji_status = status;
            }
        }
    }
}
