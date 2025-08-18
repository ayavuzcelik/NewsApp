package com.adm.newsapp.domain.usecases

import com.adm.newsapp.domain.manager.LocalUserManager

class SaveAppEntry (private val localUserManager: LocalUserManager){
    suspend operator fun invoke(){
        localUserManager.saveAppEntry()
    }
}