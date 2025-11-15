$(document).ready(function() {
    loadThumbnails();

    function loadThumbnails() {
        $.getJSON('/fotos', function(data) { 
            let thumbnails = $('#thumbnails');
            thumbnails.empty();
            $.each(data, function(i, foto) {
                let thumbnail = $('<img>')
                    .attr('src', foto.rutaArchivo + foto.nombreArchivo)
                    .attr('class', 'thumbnail')
                    .attr('data-id', foto.id);
                let commentsCount = $('<span>').text(foto.comentarios.length + ' comentarios');
                thumbnails.append(thumbnail).append(commentsCount).append('<br>');
            });
        });
    }

    $('#thumbnails').on('click', 'img.thumbnail', function() {
        let fotoId = $(this).data('id');
        $('#fullsize').attr('src', '/static/uploads/medium/' + $(this).attr('src').split('/').pop()).show();
        loadComments(fotoId);
    });

    function loadComments(fotoId) {
        $.getJSON('/fotos/' + fotoId + '/comentarios', function(data) {
            let commentsDiv = $('#comments');
            commentsDiv.empty();
            $.each(data, function(i, comment) {
                commentsDiv.append('<div><strong>' + comment.nombre + '</strong> (' + comment.fecha + '): ' + comment.comentario + '</div>');
            });
        });
    }

    $('#new-comment-form').on('submit', function(event) {
        event.preventDefault();
        $.ajax({
            type: 'POST',
            url: '/fotos/' + $('#fotoId').val() + '/comentario',
            data: $(this).serialize(),
            success: function() {
                loadComments($('#fotoId').val());
                $('#new-comment-form')[0].reset();
            }
        });
    });
});
