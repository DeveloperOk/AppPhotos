package com.enterprise.appphotos.presentation.view.screen.list

import android.graphics.Bitmap
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import com.enterprise.appphotos.R
import com.enterprise.appphotos.data.localdatasource.database.entity.AppPhotoItem
import com.enterprise.appphotos.data.localdatasource.database.entity.FavoritePhotoLabel
import com.enterprise.appphotos.presentation.ui.theme.ListBookScreenRowBorder
import com.enterprise.appphotos.presentation.viewmodel.list.PhotoListScreenViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch


@Composable
fun PhotoListScreen(navigateToPhotoDetailScreen: (AppPhotoItem) -> Unit,
                   photoListScreenViewModel: PhotoListScreenViewModel = hiltViewModel<PhotoListScreenViewModel>()){

    LaunchedEffect(key1 = true, block = {

        photoListScreenViewModel.getAllAppPhotoItems()

    } )

    val allAppPhotoItems = photoListScreenViewModel.mutableStateAllAppPhotoItems.collectAsStateWithLifecycle()

    LazyRow(modifier = Modifier
        .fillMaxSize()){

        item {

            LazyColumn(modifier = Modifier.padding(2.dp).fillParentMaxSize().systemBarsPadding(),
                horizontalAlignment= Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                contentPadding = PaddingValues(2.dp)
            ) {

                if(allAppPhotoItems.value.isNullOrEmpty()){

                    item{
                        Text(text = stringResource(R.string.no_data_to_display))
                    }

                }else{

                    items(allAppPhotoItems.value) { appPhotoItem ->

                        LazyColumnRow(navigateToPhotoDetailScreen = navigateToPhotoDetailScreen, appPhotoItem, photoListScreenViewModel)

                    }

                }

            }

        }

    }

}

@Composable
fun LazyColumnRow(navigateToPhotoDetailScreen: (AppPhotoItem) -> Unit, appPhotoItem: AppPhotoItem, photoListScreenViewModel:PhotoListScreenViewModel){

    Surface(shadowElevation = 10.dp,
        modifier = Modifier
            .padding(4.dp)
            .width(350.dp)
            .height(150.dp)
            .clickable {
                navigateToPhotoDetailScreen(appPhotoItem)
            },
        shape = RoundedCornerShape(15.dp),
        color = Color.White,
        border = BorderStroke(
            width = 2.dp, color = ListBookScreenRowBorder
        )
    ) {
        LazyColumnRowBody(appPhotoItem, photoListScreenViewModel)
    }

}



@Composable
fun LazyColumnRowBody(appPhotoItem: AppPhotoItem, photoListScreenViewModel:PhotoListScreenViewModel){

    val favoritePhotoLabel = remember { mutableStateOf(FavoritePhotoLabel()) }

    val imageBitmap = remember { mutableStateOf<Bitmap?>(null) }

    LaunchedEffect(key1 = true, block = {
        photoListScreenViewModel.viewModelScope.launch(Dispatchers.IO) {

            val tempBitmap = appPhotoItem.imageLocalPath?.let { photoListScreenViewModel.loadBitmapFromFile(it) }

            val tempFavoritePhotoLabel = photoListScreenViewModel.getFavoritePhotoLabel(appPhotoItem.id)

            photoListScreenViewModel.viewModelScope.launch(Dispatchers.Main) {

                imageBitmap.value = tempBitmap

                tempFavoritePhotoLabel?.let{
                    favoritePhotoLabel.value = it
                }

            }

        }
    })

    imageBitmap.value?.asImageBitmap()?.let {

        ConstraintLayout(modifier = Modifier
            .width(350.dp)
            .padding(4.dp)) {

            val (bookImage, titleAndAuthorContainer, favoriteImage) = createRefs()

            PhotoImage(modifier = Modifier.constrainAs(bookImage) {
                top.linkTo(parent.top, margin = 0.dp)
                start.linkTo(parent.start, margin = 10.dp)
                bottom.linkTo(parent.bottom, margin = 0.dp)
            }, imageBitmap = it)


            TitleContainer(modifier = Modifier.constrainAs(titleAndAuthorContainer) {
                top.linkTo(parent.top, margin = 0.dp)
                start.linkTo(bookImage.end, margin = 0.dp)
                end.linkTo(parent.end, margin = 10.dp)
                bottom.linkTo(parent.bottom, margin = 0.dp)
            }, appPhotoItem = appPhotoItem)

            FavouriteImage(modifier = Modifier
                .constrainAs(favoriteImage) {
                    top.linkTo(parent.top, margin = 10.dp)
                    end.linkTo(parent.end, margin = 10.dp)
                }, favoritePhotoLabel = favoritePhotoLabel)


        }
    }
}

@Composable
fun TitleContainer(modifier: Modifier, appPhotoItem: AppPhotoItem) {

    ConstraintLayout(modifier = modifier
        .wrapContentSize()
    ) {

        val (title, author) = createRefs()

        TitleText(modifier = Modifier.constrainAs(title) {
            top.linkTo(parent.top, margin = 0.dp)
            start.linkTo(parent.start, margin = 0.dp)
            end.linkTo(parent.end, margin = 0.dp)
            bottom.linkTo(author.top, margin = 0.dp)
        }, appPhotoItem = appPhotoItem)

    }

}

@Composable
private fun PhotoImage(
    modifier: Modifier,
    imageBitmap: ImageBitmap
) {
    Image(
        modifier = modifier
            .width(120.dp)
            .height(120.dp).clip(RoundedCornerShape(10.dp)),
        bitmap = imageBitmap,
        contentDescription = "photo",
        contentScale = ContentScale.Fit
    )
}

@Composable
fun FavouriteImage(modifier: Modifier, favoritePhotoLabel: MutableState<FavoritePhotoLabel>) {

    var favouriteImagePainter: Painter? = null
    if(favoritePhotoLabel.value.favorite){
        favouriteImagePainter = painterResource(R.drawable.ic_baseline_favorite_50)
    }else{
        favouriteImagePainter = painterResource(R.drawable.ic_baseline_favorite_border_50)
    }

    Image(
        modifier = modifier
            .width(50.dp)
            .height(50.dp),
        painter = favouriteImagePainter,
        contentDescription = "image of favorite",
        contentScale = ContentScale.Fit
    )

}


@Composable
private fun TitleText(
    modifier: Modifier,
    appPhotoItem: AppPhotoItem
) {
    LazyRow(modifier = modifier.width(180.dp).padding(horizontal = 10.dp)
    ) {

        item {
            appPhotoItem.title?.let { it1 ->
                Text(
                    text = it1,
                    Modifier.padding(2.dp),
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }

    }
}
