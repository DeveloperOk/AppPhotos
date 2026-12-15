package com.enterprise.appphotos.presentation.view.screen.detail

import android.graphics.Bitmap
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import com.enterprise.appphotos.R
import com.enterprise.appphotos.data.localdatasource.database.entity.AppPhotoItem
import com.enterprise.appphotos.data.localdatasource.database.entity.FavoritePhotoLabel
import com.enterprise.appphotos.domain.model.PhotoDetailScreenData
import com.enterprise.appphotos.presentation.viewmodel.detail.PhotoDetailScreenViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch


@Composable
fun PhotoDetailScreen(
    photoDetailScreenViewModel: PhotoDetailScreenViewModel = hiltViewModel<PhotoDetailScreenViewModel>(),
    photoDetailScreenData: PhotoDetailScreenData
){


    val appPhotoItem = photoDetailScreenViewModel.appPhotoItem.collectAsStateWithLifecycle()

    LaunchedEffect(true) {

        photoDetailScreenViewModel.getAppPhotoItem(photoDetailScreenData.id)

    }

    LazyRow(modifier = Modifier
        .fillMaxSize().background(color = Color.White).systemBarsPadding()){

        item{

            LazyColumn(modifier = Modifier
                .fillParentMaxSize(), verticalArrangement = Arrangement.Center){

                item{

                    appPhotoItem.value?.let { nonNullAppPhotoItem ->
                        MainContent(
                            photoDetailScreenViewModel = photoDetailScreenViewModel, appPhotoItem = nonNullAppPhotoItem,
                        )
                    }

                }

            }

        }

    }

}

@Composable
fun MainContent(
    photoDetailScreenViewModel: PhotoDetailScreenViewModel,
    appPhotoItem: AppPhotoItem
){


    val favoritePhotoLabel = remember { mutableStateOf(FavoritePhotoLabel()) }

    val imageBitmap = remember { mutableStateOf<Bitmap?>(null) }

    LaunchedEffect(key1 = true, block = {

        photoDetailScreenViewModel.viewModelScope.launch(Dispatchers.IO) {


            val tempBitmap = appPhotoItem.imageLocalPath?.let { photoDetailScreenViewModel.loadBitmapFromFile(it) }

            val tempFavoritePhotoLabel = appPhotoItem.id.let {
                photoDetailScreenViewModel.getFavoritePhotoLabel(
                    it
                )
            }
            photoDetailScreenViewModel.viewModelScope.launch(Dispatchers.Main) {

                imageBitmap.value = tempBitmap

                tempFavoritePhotoLabel?.let{
                    favoritePhotoLabel.value = it
                }

            }

        }

    } )

    ConstraintLayout(modifier = Modifier
        .fillMaxSize()
        .padding(4.dp)) {

        val (topSpacer, bookImage, favoriteImage, title, author, rank, publisher, description) = createRefs()

        Spacer(modifier = Modifier
            .height(100.dp)
            .width(100.dp)
            .constrainAs(topSpacer) {
                top.linkTo(parent.top, margin = 0.dp)
                start.linkTo(parent.start, margin = 0.dp)
                end.linkTo(parent.end, margin = 0.dp)
                bottom.linkTo(bookImage.top, margin = 0.dp)
            })

        BookImage(modifier = Modifier.constrainAs(bookImage) {
            top.linkTo(topSpacer.bottom, margin = 0.dp)
            start.linkTo(parent.start, margin = 0.dp)
            end.linkTo(parent.end, margin = 0.dp)
            bottom.linkTo(title.top, margin = 0.dp)
        },
            imageBitmap = imageBitmap)

        FavouriteImage(modifier = Modifier.constrainAs(favoriteImage) {
            top.linkTo(parent.top, margin = 0.dp)
            end.linkTo(parent.end, margin = 0.dp)
        },
            favoritePhotoLabel, photoDetailScreenViewModel, appPhotoItem = appPhotoItem)

        AppText(modifier = Modifier.constrainAs(title) {
            top.linkTo(bookImage.bottom, margin = 0.dp)
            start.linkTo(parent.start, margin = 0.dp)
            end.linkTo(parent.end, margin = 0.dp)
            bottom.linkTo(author.top, margin = 0.dp)
        }, label = stringResource(id = R.string.photo_detail_screen_app_photo_item_title),
            text = appPhotoItem.title)

    }

}

@Composable
private fun AppText(modifier : Modifier,
                    label: String,
                    text: String?
) {
    Text(text = buildAnnotatedString {
        withStyle(
            style = SpanStyle(
                fontWeight = FontWeight.Bold
            )
        ) {
            append(label)
        }
        withStyle(
            style = SpanStyle()
        ) {
            append(text)
        }
    },
        modifier = modifier
            .padding(2.dp),
        textAlign = TextAlign.Center)
}

@Composable
private fun FavouriteImage(
    modifier: Modifier,
    favoritePhotoLabel: MutableState<FavoritePhotoLabel>,
    photoDetailScreenViewModel: PhotoDetailScreenViewModel,
    appPhotoItem: AppPhotoItem
) {
    var favouriteImagePainter: Painter? = null
    if (favoritePhotoLabel.value.favorite) {
        favouriteImagePainter = painterResource(R.drawable.ic_baseline_favorite_100)
    } else {
        favouriteImagePainter = painterResource(R.drawable.ic_baseline_favorite_border_100)
    }

    Image(
        modifier = modifier
            .clickable {

                photoDetailScreenViewModel.viewModelScope.launch(Dispatchers.IO) {

                    var temporaryFavoritePhotoLabel =
                        appPhotoItem?.id?.let {
                            FavoritePhotoLabel(
                                it,
                                !favoritePhotoLabel.value.favorite
                            )
                        }

                    temporaryFavoritePhotoLabel?.let {

                        if(it.favorite){
                            photoDetailScreenViewModel.addFavoritePhotoLabel(
                                it
                            )
                        }else{
                            photoDetailScreenViewModel.deleteFavoritePhotoLabel(it)
                        }


                    }

                    photoDetailScreenViewModel.viewModelScope.launch(Dispatchers.Main) {

                        if (temporaryFavoritePhotoLabel != null) {
                            favoritePhotoLabel.value = temporaryFavoritePhotoLabel
                        }

                    }

                }

            }
            .width(100.dp)
            .height(100.dp),
        painter = favouriteImagePainter,
        contentDescription = "image of favorite",
        contentScale = ContentScale.Fit
    )
}

@Composable
fun BookImage(
    modifier: Modifier,
    imageBitmap: MutableState<Bitmap?>
) {

    imageBitmap.value?.asImageBitmap()?.let {
        Image(
            modifier = modifier
                .width(300.dp)
                .height(300.dp).clip(RoundedCornerShape(15.dp)),
            bitmap = it,
            contentDescription = "image of book",
            contentScale = ContentScale.Fit
        )
    }

}
